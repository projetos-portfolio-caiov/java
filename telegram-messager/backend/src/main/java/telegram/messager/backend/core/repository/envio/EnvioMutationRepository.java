package telegram.messager.backend.core.repository.envio;

import telegram.messager.backend.core.entity.envio.Envio;

import java.util.Optional;

public interface EnvioMutationRepository {

    void save(Envio input);

}
