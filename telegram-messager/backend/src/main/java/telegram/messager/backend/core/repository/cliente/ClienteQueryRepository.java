package telegram.messager.backend.core.repository.cliente;

import telegram.messager.backend.core.entity.cliente.Cliente;
import telegram.messager.backend.core.entity.mensagem.Mensagem;

import java.util.List;
import java.util.Optional;

public interface ClienteQueryRepository {

    Optional<Cliente> findById (Integer id);

    List<Cliente> findAll();
}
