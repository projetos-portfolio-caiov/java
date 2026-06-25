package telegram.messager.backend.infraestructure.adapter;

import telegram.messager.backend.application.dto.cliente.ClienteMapper;
import telegram.messager.backend.infraestructure.jpa.entity.ClienteJpaEntity;
import telegram.messager.backend.infraestructure.jpa.jpaRepositories.ClienteJpaRepository;
import telegram.messager.backend.core.entity.cliente.Cliente;
import telegram.messager.backend.core.repository.cliente.ClienteQueryRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ClienteRepositoryImplementacao implements ClienteQueryRepository {

    private final ClienteJpaRepository repository;

    public ClienteRepositoryImplementacao(ClienteJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Cliente> findById(Integer id) {
        ClienteJpaEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado: " + id));
        return Optional.of(ClienteMapper.toCliente(entity));
    }

    @Override
    public List<Cliente> findAll() {
        return repository.findAll()
                .stream()
                .map(ClienteMapper::toCliente)
                .toList();
    }
}