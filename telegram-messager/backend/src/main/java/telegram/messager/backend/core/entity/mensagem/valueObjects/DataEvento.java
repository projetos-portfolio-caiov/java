package telegram.messager.backend.core.entity.mensagem.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class DataEvento {

    private LocalDate value;
    private static final Pattern DATE_REGEX_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    private DataEvento(LocalDate value) {
        this.value = value;
    }

    public static DataEvento build(String value) {
        if (value == null
                || value.isBlank()
                || !DATE_REGEX_PATTERN.matcher(value).matches()) {
            return null;
        }

        LocalDate aux;

        try {
            aux = LocalDate.parse(value);

            // if (aux.isBefore(LocalDate.now())) {
            //     throw new DadosMalFormatados("Data: %s mal formatada!".formatted(value));
            // }
        } catch (DateTimeParseException e) {
            throw new DadosMalFormatados("Data: %s mal formatada!".formatted(value));
        }

        return new DataEvento(aux);
    }

    public LocalDate getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "DataEvento{" +
                "value='" + value + '\'' +
                '}';
    }
}
