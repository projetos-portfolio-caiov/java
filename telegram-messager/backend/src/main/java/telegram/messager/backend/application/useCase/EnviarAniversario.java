package telegram.messager.backend.application.useCase;

import telegram.messager.backend.application.dto.envio.EnvioRequest;
import telegram.messager.backend.application.dto.envio.EnvioResponse;
import telegram.messager.backend.application.service.EnvioService;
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
import java.util.Objects;

public class EnviarAniversario {

    private final MensagemQueryRepository mensagemQueryRepository;
    private final ClienteQueryRepository clienteQueryRepository;
    private final EnvioMutationRepository envioMutationRepository;
    private final ProducerService producerService;

    public EnviarAniversario(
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

        List<EnvioResponse> resposta = new ArrayList<>();

        LocalDate hoje = LocalDate.now();
        LocalDate dataAlvo = hoje.plusDays(15);

        List<Cliente> clientes = clienteQueryRepository.findAll();
        List<Integer> clientesId = new ArrayList<>();

        Mensagem mensagemAniversario = mensagemQueryRepository
                .findAll()
                .stream()
                .filter(m -> m.getTipo().getValue().equalsIgnoreCase("ANIVERSARIO"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Mensagem de aniversário não cadastrada!"));

        for (Cliente cliente : clientes) {

            LocalDate nascimento = cliente.getDataNascimento().getValue();

            boolean aniversarioEm15Dias =
                    nascimento.getDayOfMonth() == dataAlvo.getDayOfMonth()
                            && nascimento.getMonth() == dataAlvo.getMonth();

            if (aniversarioEm15Dias) {
                clientesId.add(cliente.getId());
            }
        }

        if (clientesId.isEmpty()) {
            return;
        }

        EnvioRequest request = new EnvioRequest(
                mensagemAniversario.getId(),
                clientesId
        );
        producerService.enviar(request);

        for (Integer id : clientesId) {

            LocalDateTime agora = LocalDateTime.now();

            envioMutationRepository.save(
                    Envio.build(
                            id,
                            mensagemAniversario.getId(),
                            agora.toString()
                    )
            );

            resposta.add(
                    EnvioResponse.build(
                            clientes.stream().filter(obj -> Objects.equals(obj.getId(), id)).toList().get(0),
                            mensagemAniversario,
                            agora
                    )
            );
        }
    }
}
