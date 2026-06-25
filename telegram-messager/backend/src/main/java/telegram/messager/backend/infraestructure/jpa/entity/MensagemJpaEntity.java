package telegram.messager.backend.infraestructure.jpa.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "mensagem")
public class MensagemJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador de mensagem", example = "1")
    private Integer id;

    @NotBlank
    @Size(min = 0, max = 90)
    @Schema(description = "Texto do corpo da mensagem", example = "Feliz aniversário! O que acha de estar comemorando com a gente e realizar um pedido?")
    public String texto;

    @NotBlank
    @Size(min = 0, max = 90)
    @Schema(description = "Imagem anexada na mensagem", example = "Imagem de balões, doces e bolos para uma festa de aniversário")
    public String imagem;

    @NotBlank
    @Size(min = 0, max = 90)
    @Schema(description = "Tipo da mensagem, Páscoa, aniversário, Natal, etc...", example = "Aniversário")
    public String tipo;

    @NotBlank
    @Future
    @Schema(description = "Data do evento da mensagem", example = "22/10/2025")
    public LocalDate dtEvento;

}
