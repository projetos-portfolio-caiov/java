package telegram.messager.backend.infraestructure.telegram;

import it.tdlight.client.SimpleTelegramClient;
import it.tdlight.jni.TdApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
@RequiredArgsConstructor
public class TelegramMediaService {

    private static final Pattern FLOOD_WAIT_PATTERN =
            Pattern.compile("FLOOD_WAIT_(\\d+)");

    private final SimpleTelegramClient client;
    private final TelegramSendQueue sendQueue;

    public CompletableFuture<Boolean> sendPhotoBytes(Long chatId, byte[] image, String caption) {

        CompletableFuture<Boolean> result = new CompletableFuture<>();

        if (chatId == null || chatId <= 0) {
            log.warn("[TG][INVALID_CHAT_ID] chatId={}", chatId);
            result.complete(false);
            return result;
        }

        if (image == null || image.length == 0) {
            log.warn("[TG][INVALID_IMAGE] chatId={}", chatId);
            result.complete(false);
            return result;
        }

        boolean accepted = sendQueue.enqueue(() ->
                doSend(chatId, image, caption, result)
        );

        if (!accepted) {
            log.warn("[TG][QUEUE_REJECTED] chatId={}", chatId);
            result.complete(false);
        }

        return result;
    }

    private void scheduleDelete(Path file) {
        if (file == null) return;

        CompletableFuture.delayedExecutor(10, TimeUnit.SECONDS)
                .execute(() -> safeDelete(file));
    }

    private void safeDelete(Path file) {
        try {
            if (file != null) {
                Files.deleteIfExists(file);
                log.info("[TG][CLEANUP] arquivo removido {}", file);
            }
        } catch (Exception e) {
            log.warn("[TG][CLEANUP_ERROR]", e);
        }
    }

    private void doSend(Long chatId, byte[] image, String caption,
                        CompletableFuture<Boolean> result) {

        Path tempFile = null;

        try {
            tempFile = Files.createTempFile("tg-", ".jpg");
            Files.write(tempFile, image);

            TdApi.InputFileLocal file =
                    new TdApi.InputFileLocal(tempFile.toAbsolutePath().toString());

            TdApi.InputMessagePhoto photo = new TdApi.InputMessagePhoto();
            photo.photo = file;
            photo.caption = new TdApi.FormattedText(caption, null);

            TdApi.SendMessage req = new TdApi.SendMessage();
            req.chatId = chatId;
            req.inputMessageContent = photo;

            Path finalTempFile = tempFile;

            client.send(req, res -> {

                if (res.isError()) {
                    log.error("[TG][ERROR] chatId={} erro={}", chatId, res.getError().message);
                    result.complete(false);

                    safeDelete(finalTempFile);
                    return;
                }

                log.info("[TG][OK] chatId={} msgId={}", chatId, res.get().id);

                result.complete(true);

                // 🔥 IMPORTANTE: só apaga depois de sucesso confirmado
                // MAS ainda pode falhar se TDLib ainda estiver lendo → então atraso
                scheduleDelete(finalTempFile);

            });

        } catch (Exception e) {
            log.error("[TG][FAIL] chatId={}", chatId, e);
            safeDelete(tempFile);
            result.complete(false);
        }
    }
}