package telegram.messager.backend.core.entity.cliente.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

public class PF {

    private Integer value;

    private PF(Integer value) {
        this.value = value;
    }

    public static PF build (Integer value) {
        if (value == null || value < 0 || value < 1) {
            return null;
        }
        return new PF(value);
    }

    public Integer getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "PF{" +
                "value=" + value +
                '}';
    }
}
