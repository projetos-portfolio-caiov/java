package telegram.messager.backend.infraestructure.adapter;

import telegram.messager.backend.application.dto.mensagem.MensagemMapper;
import telegram.messager.backend.infraestructure.jpa.jpaRepositories.MensagemJpaRepository;
import telegram.messager.backend.core.entity.mensagem.Mensagem;
import telegram.messager.backend.core.repository.mensagem.MensagemQueryRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class MensagemRepositoryImplementacao implements MensagemQueryRepository {

    private final MensagemJpaRepository mensagemJpaRepository;

    public MensagemRepositoryImplementacao(MensagemJpaRepository mensagemJpaRepository) {
        this.mensagemJpaRepository = mensagemJpaRepository;
    }

    @Override
    public Optional<Mensagem> findById(Integer id) {
        return Optional.of(MensagemMapper.toMensagem(mensagemJpaRepository.findById(id).get()));
    }

    @Override
    public List<Mensagem> findAll() {
        return MensagemMapper.toMensagemList(mensagemJpaRepository.findAll());
    }

    @Override
    public List<Mensagem> findByDataEventoLessThanEqual(LocalDate data) {
        return MensagemMapper.toMensagemList(
                mensagemJpaRepository.findByDtEventoLessThanEqual(data)
        );
    }
}
