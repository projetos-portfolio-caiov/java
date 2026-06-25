package telegram.messager.backend.infraestructure.jpa.jpaRepositories;

import telegram.messager.backend.infraestructure.jpa.entity.MensagemJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MensagemJpaRepository extends JpaRepository<MensagemJpaEntity, Integer> {
    List<MensagemJpaEntity> findByDtEventoLessThanEqual(LocalDate data);
}
