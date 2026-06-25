package telegram.messager.backend.application.dto.envio;

import java.util.List;

public class EnvioRequest {

    public Integer mensagemId;
    public List<Integer> clienteIds;

    public EnvioRequest(Integer mensagemId, List<Integer> clienteIds) {
        this.mensagemId = mensagemId;
        this.clienteIds = clienteIds;
    }

    public EnvioRequest() {
    }

    public List<Integer> getClienteIds() {
        return clienteIds;
    }

    public Integer getMensagemId() {
        return mensagemId;
    }

    @Override
    public String toString() {
        return "EnvioRequest{" +
                "clienteIds=" + clienteIds +
                ", mensagemId=" + mensagemId +
                '}';
    }
}