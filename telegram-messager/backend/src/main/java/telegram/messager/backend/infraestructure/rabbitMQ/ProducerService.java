package telegram.messager.backend.infraestructure.rabbitMQ;

import telegram.messager.backend.application.dto.envio.EnvioRequest;
import telegram.messager.backend.application.dto.envio.EnvioResponse;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProducerService {

    private final RabbitTemplate rabbitTemplate;
    private final RabbitPropertiesConfiguration properties;

    public ProducerService(RabbitTemplate rabbitTemplate, RabbitPropertiesConfiguration properties) {
        this.rabbitTemplate = rabbitTemplate;
        this.properties = properties;
    }

    public void enviar(EnvioRequest envioRequest) {
        rabbitTemplate.convertAndSend(
                properties.exchange().name(),
                "",                // FanoutExchange ignora routing key
                envioRequest
        );
    }
}