package telegram.messager.backend.application.useCase;

import telegram.messager.backend.application.dto.envio.EnvioRequest;
import telegram.messager.backend.application.dto.envio.EnvioResponse;
import telegram.messager.backend.infraestructure.rabbitMQ.ProducerService;
import telegram.messager.backend.core.entity.cliente.Cliente;
import telegram.messager.backend.core.entity.envio.Envio;
import telegram.messager.backend.core.entity.mensagem.Mensagem;
import telegram.messager.backend.core.repository.cliente.ClienteQueryRepository;
import telegram.messager.backend.core.repository.envio.EnvioMutationRepository;
import telegram.messager.backend.core.repository.mensagem.MensagemQueryRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EnviarProgramado {

    private final MensagemQueryRepository mensagemQueryRepository;
    private final ClienteQueryRepository clienteQueryRepository;
    private final EnvioMutationRepository envioMutationRepository;
    private final ProducerService producerService;

    public EnviarProgramado(
            MensagemQueryRepository mensagemQueryRepository,
            ClienteQueryRepository clienteQueryRepository,
            EnvioMutationRepository envioMutationRepository,
            ProducerService producerService
    ) {
        this.mensagemQueryRepository = mensagemQueryRepository;
        this.clienteQueryRepository = clienteQueryRepository;
        this.envioMutationRepository = envioMutationRepository;
        this.producerService = producerService;
    }

    public void executar() {
        List<EnvioResponse> resp = new ArrayList<>();

        // Busca mensagens com data do evento <= hoje
        List<Mensagem> mensagens = mensagemQueryRepository
                .findByDataEventoLessThanEqual(LocalDate.now());

        List<Cliente> clientes = clienteQueryRepository.findAll();
        List<Integer> clientesId = clientes.stream().map(Cliente::getId).toList();

        List<EnvioRequest> envios = new ArrayList<>();

        for (Mensagem mensagem : mensagens) {
            EnvioRequest request = new EnvioRequest();
            request.mensagemId = mensagem.getId();
            request.clienteIds = clientesId;

            producerService.enviar(request);

            for (Cliente cliente : clientes) {
                LocalDateTime agora = LocalDateTime.now();

                // Persiste o registro de envio
                envioMutationRepository.save(Envio.build(
                        cliente.getId(),
                        mensagem.getId(),
                        agora.toString()
                ));
            }
        }
    }
}
