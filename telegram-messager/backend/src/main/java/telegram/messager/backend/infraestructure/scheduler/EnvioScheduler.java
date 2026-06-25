package telegram.messager.backend.infraestructure.scheduler;

import telegram.messager.backend.application.useCase.EnviarAniversario;
import telegram.messager.backend.application.useCase.EnviarProgramado;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EnvioScheduler {

    private final EnviarProgramado enviarProgramado;
    private final EnviarAniversario enviarAniversario;

    public EnvioScheduler(
            EnviarProgramado enviarProgramado,
            EnviarAniversario enviarAniversario
    ) {
        this.enviarProgramado = enviarProgramado;
        this.enviarAniversario = enviarAniversario;
    }

    @Scheduled(cron = "0 0 8 * * *")
    public void executarEnvioProgramado() {
        enviarProgramado.executar();
    }

    @Scheduled(cron = "0 0 6 * * *")
    public void executarEnvioAniversario() {
        enviarAniversario.executar();
    }
}