package telegram.messager.backend.application.useCase;

import telegram.messager.backend.application.dto.usuario.UsuarioDetalhes;
import telegram.messager.backend.application.dto.usuario.UsuarioMapper;
import telegram.messager.backend.application.dto.usuario.UsuarioTokenResponse;
import telegram.messager.backend.infraestructure.config.security.GerenciadorTokenJwt;
import telegram.messager.backend.core.entity.usuario.Usuario;
import telegram.messager.backend.core.exception.DadoNaoEncontradoException;
import telegram.messager.backend.core.repository.usuario.UsuarioQueryRepository;
import org.aspectj.apache.bcel.generic.RET;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

public class Autenticar {

    private final UsuarioQueryRepository repository;
    private PasswordEncoder passwordEncoder;
    private GerenciadorTokenJwt gerenciadorTokenJwt;
    private AuthenticationManager authenticationManager;

    public Autenticar(UsuarioQueryRepository repository, PasswordEncoder passwordEncoder, GerenciadorTokenJwt gerenciadorTokenJwt, AuthenticationManager authenticationManager) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.gerenciadorTokenJwt = gerenciadorTokenJwt;
        this.authenticationManager = authenticationManager;
    }

    public UsuarioTokenResponse executar(Usuario input) {
        final UsernamePasswordAuthenticationToken credentials = new UsernamePasswordAuthenticationToken(
                input.getEmail().getValue(), input.getPassword().getValue());

        try {
            final Authentication authentication = this.authenticationManager.authenticate(credentials);
            System.out.println("teste 2");
            Usuario funcionarioAutenticado =
                    repository.findByEmail(input.getEmail().getValue())
                            .orElseThrow(
                                    ()-> new ResponseStatusException(404, "Email do usuario não cadastrado", null)
                            );
            System.out.println("teste 3");

            SecurityContextHolder.getContext().setAuthentication(authentication);
            System.out.println("teste 4");

            final String token = gerenciadorTokenJwt.generateToken(authentication);
            System.out.println("teste 5");

            return UsuarioMapper.toUsuarioTokenResponse(funcionarioAutenticado, token);
        } catch (Exception e){
            throw new BadCredentialsException("Credenciais inválidas");
        }
    }
}
