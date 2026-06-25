package telegram.messager.backend.core.entity.cliente.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

public class Tipo {

    private Integer value;

    private Tipo(Integer value) {
        this.value = value;
    }

    public static Tipo build (Integer value) {
        if (value == null
                || value < 0
                || value > 2) {
            return null;
        }
        return new Tipo(value);
    }

    public Integer getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Tipo{" +
                "value=" + value +
                '}';
    }
}
