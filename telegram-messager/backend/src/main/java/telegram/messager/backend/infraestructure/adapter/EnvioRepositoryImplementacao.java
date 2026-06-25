package telegram.messager.backend.infraestructure.adapter;

import telegram.messager.backend.application.dto.envio.EnvioMapper;
import telegram.messager.backend.application.dto.mensagem.MensagemMapper;
import telegram.messager.backend.infraestructure.jpa.entity.ClienteJpaEntity;
import telegram.messager.backend.infraestructure.jpa.entity.EnvioJpaEntity;
import telegram.messager.backend.infraestructure.jpa.entity.MensagemJpaEntity;
import telegram.messager.backend.infraestructure.jpa.jpaRepositories.EnvioJpaRepository;
import telegram.messager.backend.core.entity.envio.Envio;
import telegram.messager.backend.core.repository.envio.EnvioMutationRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class EnvioRepositoryImplementacao implements EnvioMutationRepository {

    private final EnvioJpaRepository repository;

    public EnvioRepositoryImplementacao(EnvioJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Envio input) {
        this.repository.save(EnvioMapper.toEnvioJpa(input));
    }
}
