package telegram.messager.backend.core.entity.envio.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class DataHoraEnvio {

    private LocalDateTime value;
    private static final Pattern DATE_REGEX_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    private DataHoraEnvio(LocalDateTime value) {
        this.value = value;
    }

    public static DataHoraEnvio build(String value) {
        if (value == null
                || value.isBlank()
                || DATE_REGEX_PATTERN.matcher(value).matches()) {
            throw new DadosMalFormatados("Data: %s mal formatada! 1".formatted(value));
        }

        LocalDateTime aux;

        try {
            aux = LocalDateTime.parse(value);

            if (aux.isAfter(LocalDateTime.now())) {
                throw new DadosMalFormatados("Data: %s mal formatada! 2".formatted(value));
            }
        } catch (DateTimeParseException e) {
            throw new DadosMalFormatados("Data: %s mal formatada!".formatted(value));
        }

        return new DataHoraEnvio(aux);
    }

    public LocalDateTime getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "DataHoraEnvio{" +
                "value='" + value + '\'' +
                '}';
    }
}
