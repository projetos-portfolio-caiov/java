package telegram.messager.backend.infraestructure.jpa.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "cliente")
public class ClienteJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador do cliente.", example = "1")
    private Integer id;

    @Schema(description = "Nome do cliente", example = "Maria Silva")
    private String nome;

    @Past
    @Schema(description = "Data de nascimento do cliente", example = "2000/01/01")
    private LocalDate dtNasc;

    @NotBlank
    @Column(unique = true)
    @Size(min = 13, max = 13)
    @Schema(description = "Número de telefone do cliente", example = "11 9 12345678")
    private String telefone;

    @NotNull
    @Positive
    @Min(value = 0)
    @Max(value = 1)
    @Schema(description = "Tipo de pessoa", example = "Cliente PF / Cliente PJ")
    private Integer pf;

    @NotNull
    @Min(value = 0)
    @Max(value = 2)
    @Schema(description = "Tipo do cliente", example = "Cliente de revenda / Cliente pessoa física")
    private Integer tipo;
}