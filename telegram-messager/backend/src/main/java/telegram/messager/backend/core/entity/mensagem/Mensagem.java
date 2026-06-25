package telegram.messager.backend.core.entity.mensagem;

import telegram.messager.backend.core.entity.mensagem.valueObjects.DataEvento;
import telegram.messager.backend.core.entity.mensagem.valueObjects.Imagem;
import telegram.messager.backend.core.entity.mensagem.valueObjects.Texto;
import telegram.messager.backend.core.entity.mensagem.valueObjects.Tipo;

public class Mensagem {

    private Integer id;
    private Texto texto;
    private Imagem imagem;
    private Tipo tipo;
    private DataEvento dataEvento;

    private Mensagem(Integer id, Texto texto, Imagem imagem, Tipo tipo, DataEvento dataEvento) {
        this.id = id;
        this.texto = texto;
        this.imagem = imagem;
        this.tipo = tipo;
        this.dataEvento = dataEvento;
    }

    public static Mensagem build (
            Integer id,
            String texto,
            String imagem,
            String tipo,
            String dataEvento
    ) {
        Texto textoAux = Texto.build(texto);
        Imagem imagemAux = Imagem.build(imagem);
        Tipo tipoAux = Tipo.build(tipo);
        DataEvento dataEventoAux = DataEvento.build(dataEvento);

        return new Mensagem(id, textoAux, imagemAux, tipoAux, dataEventoAux);
    }

    public static Mensagem rebuild() {
        return null;
    }

    public Integer getId() {
        return id;
    }

    public Texto getTexto() {
        return texto;
    }

    public Imagem getImagem() {
        return imagem;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public DataEvento getDataEvento() {
        return dataEvento;
    }

    @Override
    public String toString() {
        return "Mensagem{" +
                "texto=" + texto +
                ", imagem=" + imagem +
                ", tipo=" + tipo +
                ", dataEvento=" + dataEvento +
                '}';
    }
}
