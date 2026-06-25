package telegram.messager.backend.application.dto.mensagem;

import telegram.messager.backend.infraestructure.jpa.entity.MensagemJpaEntity;
import telegram.messager.backend.core.entity.mensagem.Mensagem;

import java.util.List;

public class MensagemMapper {

    public static MensagemJpaEntity toMensagemJpa (Mensagem input) {
        MensagemJpaEntity jpa = new MensagemJpaEntity();
        jpa.setTipo(input.getTipo().getValue());
        jpa.setDtEvento(input.getDataEvento().getValue());
        jpa.setTexto(input.getTexto().getValue());
        jpa.setImagem(input.getImagem().getValue());

        return jpa;
    }

    public static List<MensagemJpaEntity> toMensagemJpaList (List<Mensagem> list) {
        return list
                .stream()
                .map(MensagemMapper::toMensagemJpa)
                .toList();
    }

    public static Mensagem toMensagem (MensagemJpaEntity input) {
        return Mensagem.build(
                input.getId(),
                input.getTexto(),
                input.getImagem(),
                input.getTipo(),
                input.getDtEvento().toString()
        );
    }

    public static List<Mensagem> toMensagemList(List<MensagemJpaEntity> list) {
        return list
                .stream()
                .map(MensagemMapper::toMensagem)
                .toList();
    }
}
