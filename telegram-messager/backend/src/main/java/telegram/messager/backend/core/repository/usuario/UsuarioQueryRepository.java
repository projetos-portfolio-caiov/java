package telegram.messager.backend.core.repository.usuario;

import telegram.messager.backend.core.entity.usuario.Usuario;

import java.util.Optional;

public interface UsuarioQueryRepository {

    Optional<Usuario> findByEmail(String email);
}
