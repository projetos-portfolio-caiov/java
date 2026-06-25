package telegram.messager.backend.application.dto.envio;

import telegram.messager.backend.infraestructure.jpa.entity.EnvioJpaEntity;
import telegram.messager.backend.core.entity.envio.Envio;

import java.util.List;

public class EnvioMapper {

     public static EnvioJpaEntity toEnvioJpa (Envio envio) {
             EnvioJpaEntity jpa = new EnvioJpaEntity();
             jpa.setClienteId(envio.getClienteId().getValue());
             jpa.setMensagemId(envio.getMensagemId().getValue());
             jpa.setDataHora(envio.getDataHoraEnvio().getValue());
             return jpa;
     }

     public static List<EnvioJpaEntity> toEnvioJpaList (List<Envio> list) {
         return list
                 .stream()
                 .map(EnvioMapper::toEnvioJpa)
                 .toList();
     }

    public static Envio toEnvio (EnvioJpaEntity input) {
        return Envio.build(
                input.getClienteId(),
                input.getMensagemId(),
                input.getDataHora().toString()
        );
    }

    public static List<Envio> toEnvioList (List<EnvioJpaEntity> list) {
         return list
                 .stream()
                 .map(EnvioMapper::toEnvio)
                 .toList();
    }
}
