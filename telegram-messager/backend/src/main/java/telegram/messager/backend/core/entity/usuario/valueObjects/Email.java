package telegram.messager.backend.core.entity.usuario.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

import java.util.regex.Pattern;

public class Email {

    private String value;
    private static final Pattern REGEX_EMAIL = Pattern.compile("/^[a-z0-9.]+@[a-z0-9]+\\.[a-z]+\\.[a-z]?$/i");

    private Email(String value) {
        this.value = value;
    }

    public static Email build(
            String value
    ) {
        if (
                value == null
                        || value.isBlank()
                        || REGEX_EMAIL.matcher(value).matches()
        ) {
            throw new DadosMalFormatados("Email: %s mal formatado!".formatted(value));
        }
        return new Email(value);
    }

    public String getValue() {
        return this.value;
    }
}
