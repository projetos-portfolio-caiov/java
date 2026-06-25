package telegram.messager.backend.core.entity.mensagem.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

public class Tipo {

    private String value;

    private Tipo(String value) {
        this.value = value;
    }

    public static Tipo build(String value) {
        if (value.isBlank()) {
            return null;
        }
        return new Tipo(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Tipo{" +
                "value='" + value + '\'' +
                '}';
    }
}
