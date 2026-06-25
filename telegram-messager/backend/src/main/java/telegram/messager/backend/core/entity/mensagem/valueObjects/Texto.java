package telegram.messager.backend.core.entity.mensagem.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

public class Texto {

    private String value;

    private Texto(String value) {
        this.value = value;
    }

    public static Texto build(String value) {
        if (value.isBlank() || value.length() < 8) {
            return null;
        }
        return new Texto(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Texto{" +
                "value='" + value + '\'' +
                '}';
    }
}
