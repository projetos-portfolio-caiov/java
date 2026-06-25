package telegram.messager.backend.core.entity.usuario.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

import java.util.regex.Pattern;

public class Password {

    private String value;

    private Password(String value) {
        this.value = value;
    }

    public static Password build(
            String value
    ) {
        if (
                value == null
                        || value.isBlank()
        ) {
            throw new DadosMalFormatados("Senha: %s mal formatada!".formatted(value));
        }
        return new Password(value);
    }

    public String getValue() {
        return this.value;
    }
}
