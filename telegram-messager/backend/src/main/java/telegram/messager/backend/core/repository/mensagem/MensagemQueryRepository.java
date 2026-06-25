package telegram.messager.backend.core.repository.mensagem;

import telegram.messager.backend.core.entity.mensagem.Mensagem;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MensagemQueryRepository {

    Optional<Mensagem> findById (Integer id);

    List<Mensagem> findAll();

    List<Mensagem> findByDataEventoLessThanEqual(LocalDate data);
}
