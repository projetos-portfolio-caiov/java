package telegram.messager.backend.core.entity.cliente.valueObjects;

import telegram.messager.backend.core.entity.mensagem.valueObjects.DataEvento;
import telegram.messager.backend.core.exception.DadosMalFormatados;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class DataNascimento {

    private LocalDate value;
    private static final Pattern DATE_REGEX_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    private DataNascimento(LocalDate value) {
        this.value = value;
    }

    public static DataNascimento build(String value) {
        if (value == null
                || value.isBlank()
                || !DATE_REGEX_PATTERN.matcher(value).matches()) {
            return null;
        }

        LocalDate aux;

        try {
            aux = LocalDate.parse(value);

        } catch (DateTimeParseException e) {
            throw new DadosMalFormatados("Data: %s mal formatada! 3".formatted(value));
        }

        return new DataNascimento(aux);
    }

    public LocalDate getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "DataNascimento{" +
                "value='" + value + '\'' +
                '}';
    }
}
