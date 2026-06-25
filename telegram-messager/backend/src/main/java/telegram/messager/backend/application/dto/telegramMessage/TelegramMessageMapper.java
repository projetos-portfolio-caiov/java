package telegram.messager.backend.application.dto.telegramMessage;

import telegram.messager.backend.application.dto.image.ImageS3Dto;
import telegram.messager.backend.core.entity.cliente.Cliente;
import telegram.messager.backend.core.entity.mensagem.Mensagem;

import java.io.InputStream;

public class TelegramMessageMapper {

    public TelegramMessageDTO criarMensagem(
            Mensagem mensagemInput,
            InputStream imagem
    ) {
        String titulo = mensagemInput.getTipo().getValue();
        String corpo = mensagemInput.getTexto().getValue();
        ImageS3Dto img = new ImageS3Dto(imagem);

        return new TelegramMessageDTO(
                titulo,
                corpo,
                img
        );
    }
}
