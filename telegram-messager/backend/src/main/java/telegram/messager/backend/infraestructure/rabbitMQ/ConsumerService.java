package telegram.messager.backend.infraestructure.rabbitMQ;

import telegram.messager.backend.application.dto.envio.EnvioRequest;
import telegram.messager.backend.application.useCase.EnviarImediato;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    private final EnviarImediato enviarMensagem;

    public ConsumerService(EnviarImediato enviarMensagem) {
        this.enviarMensagem = enviarMensagem;
    }

    @RabbitListener(
            queues = RabbitConfig.QUEUE,
            containerFactory = "containerFactory"
    )
    public void consumirMensagem(EnvioRequest mensagem) {
        System.out.println("Mensagem recebida da fila: " + mensagem);
        enviarMensagem.executar(mensagem);
    }
}