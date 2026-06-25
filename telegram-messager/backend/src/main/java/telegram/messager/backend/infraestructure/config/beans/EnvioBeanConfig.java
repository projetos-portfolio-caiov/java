package telegram.messager.backend.infraestructure.config.beans;

import telegram.messager.backend.application.service.EnvioService;
import telegram.messager.backend.application.useCase.EnviarAniversario;
import telegram.messager.backend.application.useCase.EnviarImediato;
import telegram.messager.backend.application.useCase.EnviarProgramado;
import telegram.messager.backend.infraestructure.adapter.ClienteRepositoryImplementacao;
import telegram.messager.backend.infraestructure.adapter.MensagemRepositoryImplementacao;
import telegram.messager.backend.infraestructure.rabbitMQ.ProducerService;
import telegram.messager.backend.core.repository.envio.EnvioMutationRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "telegram.enabled", havingValue = "true", matchIfMissing = true)
public class EnvioBeanConfig {

    @Bean
    public EnviarAniversario enviarAniversarioUseCase(
            MensagemRepositoryImplementacao mensagemQueryRepository,
            ClienteRepositoryImplementacao clienteQueryRepository,
            EnvioMutationRepository envioMutationRepository,
            ProducerService producerService
    ) {
        return new EnviarAniversario(mensagemQueryRepository, clienteQueryRepository, envioMutationRepository, producerService);
    }

    @Bean
    public EnviarImediato enviarImediatoUseCase(
            MensagemRepositoryImplementacao mensagemQueryRepository,
            ClienteRepositoryImplementacao clienteQueryRepository,
            EnvioMutationRepository envioMutationRepository,
            EnvioService service
    ) {
        return new EnviarImediato(mensagemQueryRepository, clienteQueryRepository, envioMutationRepository, service);
    }

    @Bean
    public EnviarProgramado enviarProgramadoUseCase(
            MensagemRepositoryImplementacao mensagemQueryRepository,
            ClienteRepositoryImplementacao clienteQueryRepository,
            EnvioMutationRepository envioMutationRepository,
            ProducerService producerService
    ) {
        return new EnviarProgramado(mensagemQueryRepository, clienteQueryRepository, envioMutationRepository, producerService);
    }
}
