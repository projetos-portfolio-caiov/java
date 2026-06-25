package telegram.messager.backend.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import telegram.messager.backend.infraestructure.AWS.S3Service;
import telegram.messager.backend.infraestructure.cache.ChatCacheService;
import telegram.messager.backend.infraestructure.telegram.TelegramContactService;
import telegram.messager.backend.infraestructure.telegram.TelegramMediaService;
import telegram.messager.backend.core.entity.cliente.Cliente;
import telegram.messager.backend.core.entity.mensagem.Mensagem;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
@RequiredArgsConstructor
public class EnvioService {

    private final TelegramMediaService mediaService;
    private final ChatCacheService cache;
    private final S3Service s3Service;
    private final TelegramContactService telegramContactService;

    public CompletableFuture<Boolean> enviarMensagem(Mensagem mensagem, Cliente cliente) {

        String phone = cliente.getTelefone().getValue();

        Long cached = cache.get(phone);

        CompletableFuture<Long> chatFuture =
                (cached != null && cached > 0)
                        ? CompletableFuture.completedFuture(cached)
                        : telegramContactService.resolve(phone);

        return chatFuture
                .handle((chatId, ex) -> {

                    if (ex != null) {
                        log.warn("[ENVIO][CHAT_RESOLVE_FAIL] phone={} error={}",
                                phone, ex.getMessage());
                        return null;
                    }

                    return chatId;
                })
                .thenCompose(chatId -> {

                    if (chatId == null || chatId <= 0) {
                        log.warn("[ENVIO][INVALID_CHAT] phone={}", phone);
                        return CompletableFuture.completedFuture(false);
                    }

                    byte[] image = s3Service.baixarArquivoBytes(
                            "img/msg/" + mensagem.getImagem().getValue()
                    );

                    return mediaService.sendPhotoBytes(
                            chatId,
                            image,
                            mensagem.getTexto().getValue()
                    );
                })
                .exceptionally(e -> {
                    log.error("[ENVIO][ERROR] phone={}", phone, e);
                    return false;
                });
    }
}