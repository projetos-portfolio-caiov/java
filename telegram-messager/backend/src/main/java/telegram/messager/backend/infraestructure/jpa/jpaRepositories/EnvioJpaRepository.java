package telegram.messager.backend.infraestructure.jpa.jpaRepositories;

import telegram.messager.backend.infraestructure.jpa.entity.EnvioJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnvioJpaRepository extends JpaRepository<EnvioJpaEntity, Integer> {
}
