package telegram.messager.backend.infraestructure.telegram;

import it.tdlight.client.SimpleTelegramClient;
import it.tdlight.jni.TdApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import telegram.messager.backend.infraestructure.cache.ChatCacheService;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
@RequiredArgsConstructor
public class TelegramContactService {

    private final SimpleTelegramClient client;
    private final ChatCacheService cache;

    public CompletableFuture<Long> resolve(String phone) {

        Long cached = cache.get(phone);
        if (cached != null && cached > 0) {
            return CompletableFuture.completedFuture(cached);
        }

        CompletableFuture<Long> future = new CompletableFuture<>();

        TdApi.Contact contact = new TdApi.Contact(
                phone,
                "temp",
                "",
                null,
                0
        );

        client.send(
                new TdApi.ImportContacts(new TdApi.Contact[]{contact}),
                result -> {

                    if (result.isError()) {
                        future.completeExceptionally(
                                new RuntimeException("IMPORT_CONTACTS_FAILED: " +
                                        result.getError().message)
                        );
                        return;
                    }

                    TdApi.ImportedContacts imported = result.get();

                    // 🔥 FIX PRINCIPAL: trata vazio como NEGÓCIO NORMAL
                    if (imported.userIds == null || imported.userIds.length == 0) {
                        log.warn("[TG][CONTACT_NOT_FOUND] phone={}", phone);

                        future.completeExceptionally(
                                new RuntimeException("CONTACT_NOT_FOUND")
                        );
                        return;
                    }

                    long userId = imported.userIds[0];

                    if (userId <= 0) {
                        log.warn("[TG][INVALID_USER_ID] phone={} userId={}", phone, userId);

                        future.completeExceptionally(
                                new RuntimeException("INVALID_USER_ID: " + userId)
                        );
                        return;
                    }

                    client.send(
                            new TdApi.CreatePrivateChat(userId, false),
                            chatResult -> {

                                if (chatResult.isError()) {
                                    future.completeExceptionally(
                                            new RuntimeException("CREATE_CHAT_FAILED: " +
                                                    chatResult.getError().message)
                                    );
                                    return;
                                }

                                long chatId = chatResult.get().id;

                                if (chatId <= 0) {
                                    future.completeExceptionally(
                                            new RuntimeException("INVALID_CHAT_ID")
                                    );
                                    return;
                                }

                                cache.put(phone, chatId);
                                future.complete(chatId);
                            }
                    );
                }
        );

        return future;
    }
}