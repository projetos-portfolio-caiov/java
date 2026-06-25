package telegram.messager.backend.application.useCase;

import lombok.extern.slf4j.Slf4j;
import telegram.messager.backend.application.dto.envio.EnvioRequest;
import telegram.messager.backend.application.dto.envio.EnvioResponse;
import telegram.messager.backend.application.service.EnvioService;
import telegram.messager.backend.core.entity.cliente.Cliente;
import telegram.messager.backend.core.entity.envio.Envio;
import telegram.messager.backend.core.entity.mensagem.Mensagem;
import telegram.messager.backend.core.repository.cliente.ClienteQueryRepository;
import telegram.messager.backend.core.repository.envio.EnvioMutationRepository;
import telegram.messager.backend.core.repository.mensagem.MensagemQueryRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class EnviarImediato {

    private final MensagemQueryRepository mensagemQueryRepository;
    private final ClienteQueryRepository clienteQueryRepository;
    private final EnvioMutationRepository envioMutationRepository;
    private final EnvioService service;

    public EnviarImediato(
            MensagemQueryRepository mensagemQueryRepository,
            ClienteQueryRepository clienteQueryRepository,
            EnvioMutationRepository envioMutationRepository,
            EnvioService service
    ) {
        this.mensagemQueryRepository = mensagemQueryRepository;
        this.clienteQueryRepository = clienteQueryRepository;
        this.envioMutationRepository = envioMutationRepository;
        this.service = service;
    }

    public List<EnvioResponse> executar(EnvioRequest request) {
        List<EnvioResponse> respostas = new ArrayList<>();

        Mensagem mensagem = mensagemQueryRepository
                .findById(request.getMensagemId())
                .orElseThrow(() -> new RuntimeException("Mensagem não encontrada: " + request.getMensagemId()));

        for (Integer clienteId : request.getClienteIds()) {

            Cliente cliente = clienteQueryRepository
                    .findById(clienteId)
                    .orElseThrow(() -> new RuntimeException("Cliente não encontrado: " + clienteId));

            LocalDateTime agora = LocalDateTime.now();

            Boolean enviado = service.enviarMensagem(mensagem, cliente).join();

            log.info("[ENVIO][IMEDIATO] clienteId={} phone={} enviado={}",
                    clienteId,
                    cliente.getTelefone().getValue(),
                    enviado);

            envioMutationRepository.save(Envio.build(
                    clienteId,
                    request.getMensagemId(),
                    agora.toString()
            ));

            respostas.add(EnvioResponse.build(cliente, mensagem, agora));
        }

        return respostas;
    }
}