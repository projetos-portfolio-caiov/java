package telegram.messager.backend.application.dto.cliente;

import telegram.messager.backend.infraestructure.jpa.entity.ClienteJpaEntity;
import telegram.messager.backend.core.entity.cliente.Cliente;

import java.util.List;

public class ClienteMapper {

    // =========================
    // DOMAIN -> JPA
    // =========================
    public static ClienteJpaEntity toClienteJpa(Cliente input) {

        ClienteJpaEntity jpa = new ClienteJpaEntity();

        jpa.setId(input.getId());
        jpa.setNome(input.getNome().getValue());

        jpa.setDtNasc(
                input.getDataNascimento() != null
                        ? input.getDataNascimento().getValue()
                        : null
        );

        jpa.setTelefone(input.getTelefone().getValue());
        jpa.setPf(input.getPf().getValue());
        jpa.setTipo(input.getTipo().getValue());

        return jpa;
    }

    public static List<ClienteJpaEntity> toClienteJpaList(List<Cliente> list) {
        return list.stream()
                .map(ClienteMapper::toClienteJpa)
                .toList();
    }

    // =========================
    // JPA -> DOMAIN
    // =========================
    public static Cliente toCliente(ClienteJpaEntity input) {

        if (input == null) return null;

        return Cliente.build(
                input.getId(),
                input.getNome(),

                // 🔥 proteção total contra null
                input.getDtNasc() != null
                        ? input.getDtNasc().toString()
                        : null,

                input.getTelefone(),
                input.getPf(),
                input.getTipo()
        );
    }

    public static List<Cliente> toClienteList(List<ClienteJpaEntity> list) {
        return list.stream()
                .map(ClienteMapper::toCliente)
                .toList();
    }
}