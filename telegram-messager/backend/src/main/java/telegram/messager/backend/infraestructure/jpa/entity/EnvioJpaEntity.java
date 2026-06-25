package telegram.messager.backend.infraestructure.jpa.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import telegram.messager.backend.infraestructure.jpa.compostKeys.EnvioId;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "envio")
@IdClass(EnvioId.class)
public class EnvioJpaEntity {

    @Id
    @Column(name = "cliente_id")
    @Schema(description = "Cliente que recebeu a mensagem", example = "John Doe, 11 9 12345678")
    private Integer clienteId;

    @Id
    @Column(name = "mensagem_id")
    @Schema(description = "Mensagem enviada", example = "Feliz ano novo! ...")
    private Integer mensagemId;

    @DateTimeFormat
    @Column(name = "dtHora")
    @Schema(description = "Data e hora que foi realizada a compra", example = "22/10/2025 13:30")
    private LocalDateTime dataHora;
}
