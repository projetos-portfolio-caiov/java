package telegram.messager.backend.core.entity.envio.valueObjects;

import telegram.messager.backend.core.exception.DadosMalFormatados;

public class MensagemId {

    private Integer value;

    private MensagemId(Integer value) {
        this.value = value;
    }

    public static MensagemId build(Integer value) {
        if (value == null || value <= 0) {
            throw new DadosMalFormatados("Id de Mensagem inválido: %s mal formatado!".formatted(value));
        }
        return new MensagemId(value);
    }

    public Integer getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "MensagemId{" +
                "value='" + value + '\'' +
                '}';
    }
}
