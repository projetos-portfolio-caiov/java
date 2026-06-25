package telegram.messager.backend.core.entity.mensagem.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

public class Imagem {

    private String value;

    private Imagem(String value) {
        this.value = value;
    }

    public static Imagem build(String value) {
        if (
                value.isBlank()
                // || value.length() < 8
                 // || !value.contains("s3://")
        ) {
            return null;
        }
        return new Imagem(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Imagem{" +
                "value='" + value + '\'' +
                '}';
    }
}
