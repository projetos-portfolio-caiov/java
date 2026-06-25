package telegram.messager.backend.infraestructure.adapter;

import telegram.messager.backend.application.dto.usuario.UsuarioMapper;
import telegram.messager.backend.infraestructure.jpa.jpaRepositories.UsuarioJpaRepository;
import telegram.messager.backend.core.entity.usuario.Usuario;
import telegram.messager.backend.core.repository.usuario.UsuarioQueryRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioRepositoryImplementacao implements UsuarioQueryRepository {

    private final UsuarioJpaRepository jpaRepository;

    public UsuarioRepositoryImplementacao(UsuarioJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return Optional.of(UsuarioMapper.toUsuarioFromJpa(jpaRepository.findByEmail(email).get()));
    }
}
