package telegram.messager.backend.infraestructure.jpa.jpaRepositories;

import telegram.messager.backend.infraestructure.jpa.entity.UsuarioJpaEntity;
import telegram.messager.backend.core.entity.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioJpaEntity, Integer> {
    Optional<UsuarioJpaEntity> findByEmail(String email);
}
