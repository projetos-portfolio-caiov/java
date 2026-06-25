package telegram.messager.backend.infraestructure.jpa.jpaRepositories;

import telegram.messager.backend.infraestructure.jpa.entity.ClienteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteJpaRepository extends JpaRepository<ClienteJpaEntity, Integer> {
}
