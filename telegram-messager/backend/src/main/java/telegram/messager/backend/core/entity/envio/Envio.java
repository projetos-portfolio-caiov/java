package telegram.messager.backend.core.entity.envio;

import telegram.messager.backend.core.entity.envio.valueObjects.ClienteId;
import telegram.messager.backend.core.entity.envio.valueObjects.DataHoraEnvio;
import telegram.messager.backend.core.entity.envio.valueObjects.MensagemId;

public class Envio {

    private ClienteId clienteId;
    private MensagemId mensagemId;
    private DataHoraEnvio dataHoraEnvio;

    private Envio(ClienteId clienteId, MensagemId mensagemId, DataHoraEnvio dataHoraEnvio) {
        this.clienteId = clienteId;
        this.mensagemId = mensagemId;
        this.dataHoraEnvio = dataHoraEnvio;
    }

    public static Envio build(
            Integer clienteId,
            Integer mensagemId,
            String dataHoraEnvio
    ) {
        ClienteId clienteIdAux = ClienteId.build(clienteId);
        MensagemId mensagemIdAux = MensagemId.build(mensagemId);
        DataHoraEnvio dataHoraEnvioAux = DataHoraEnvio.build(dataHoraEnvio);

        return new Envio(clienteIdAux, mensagemIdAux, dataHoraEnvioAux);
    }

    public ClienteId getClienteId() {
        return clienteId;
    }

    public MensagemId getMensagemId() {
        return mensagemId;
    }

    public DataHoraEnvio getDataHoraEnvio() {
        return dataHoraEnvio;
    }

    @Override
    public String toString() {
        return "Envio{" +
                "clienteId=" + clienteId +
                ", mensagemId=" + mensagemId +
                ", dataHoraEnvio=" + dataHoraEnvio +
                '}';
    }
}
