package telegram.messager.backend.application.dto.telegramMessage;

import telegram.messager.backend.application.dto.image.ImageS3Dto;

import java.io.InputStream;

public record TelegramMessageDTO(
        String titulo,
        String corpo,
        ImageS3Dto imagem
) {
}
