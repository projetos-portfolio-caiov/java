package telegram.messager.backend.application.dto.usuario;

import telegram.messager.backend.infraestructure.jpa.entity.UsuarioJpaEntity;
import telegram.messager.backend.core.entity.usuario.Usuario;

public class UsuarioMapper {

    public static Usuario toUsuarioFromJpa (UsuarioJpaEntity jpa) {
        Usuario aux = Usuario.build(
                jpa.getEmail(),
                jpa.getSenha()
        );
        aux.setUserId(jpa.getId());
        return aux;
    }

    public static UsuarioTokenResponse toUsuarioTokenResponse (Usuario aux, String token) {
        return new UsuarioTokenResponse(aux.getUserId(), aux.getEmail().getValue(), aux.getPassword().getValue(), token);
    }

    public static Usuario toUsuarioFromRequest(UsuarioLoginToken aux) {
        return Usuario.build(aux.getEmail(), aux.getSenha());
    }
}
