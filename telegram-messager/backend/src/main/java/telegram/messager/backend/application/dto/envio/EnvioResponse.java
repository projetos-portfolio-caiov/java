package telegram.messager.backend.application.dto.envio;

import telegram.messager.backend.core.entity.cliente.Cliente;
import telegram.messager.backend.core.entity.mensagem.Mensagem;

import java.time.LocalDateTime;

public class EnvioResponse {

    public Cliente cliente;
    public Mensagem mensagem;
    public LocalDateTime dataHora;

    private EnvioResponse(Cliente cliente, Mensagem mensagem, LocalDateTime dataHora) {
        this.cliente = cliente;
        this.mensagem = mensagem;
        this.dataHora = dataHora;
    }

    public static EnvioResponse build (
            Cliente cliente,
            Mensagem mensagem,
            LocalDateTime dataHora
    ) {
        return new EnvioResponse(cliente, mensagem, dataHora);
    }
}
