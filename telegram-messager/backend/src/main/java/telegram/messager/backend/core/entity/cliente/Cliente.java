package telegram.messager.backend.core.entity.cliente;

import telegram.messager.backend.core.entity.cliente.valueObjects.*;

public class Cliente {

    private Integer id;
    private Nome nome;
    private DataNascimento dataNascimento;
    private Telefone telefone;
    private PF pf;
    private Tipo tipo;

    private Cliente(
            Integer id,
            Nome nome,
            DataNascimento dataNascimento,
            Telefone telefone,
            PF pf,
            Tipo tipo
    ) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.telefone = telefone;
        this.pf = pf;
        this.tipo = tipo;
    }

    public static Cliente build(
            Integer id,
            String nome,
            String dataNascimento,
            String telefone,
            Integer pf,
            Integer tipo
    ) {
        return new Cliente(
                id,
                Nome.build(nome),
                DataNascimento.build(dataNascimento),
                Telefone.build(telefone),
                PF.build(pf),
                Tipo.build(tipo)
        );
    }

    public Integer getId() { return id; }
    public Nome getNome() { return nome; }
    public DataNascimento getDataNascimento() { return dataNascimento; }
    public Telefone getTelefone() { return telefone; }
    public PF getPf() { return pf; }
    public Tipo getTipo() { return tipo; }
}