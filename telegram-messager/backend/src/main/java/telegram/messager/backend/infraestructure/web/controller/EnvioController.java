package telegram.messager.backend.infraestructure.web.controller;

import telegram.messager.backend.application.dto.envio.EnvioRequest;
import telegram.messager.backend.application.dto.envio.EnvioResponse;
import telegram.messager.backend.application.useCase.EnviarAniversario;
import telegram.messager.backend.application.useCase.EnviarImediato;
import telegram.messager.backend.application.useCase.EnviarProgramado;
import telegram.messager.backend.core.entity.mensagem.Mensagem;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/envio")
public class EnvioController {

    private final EnviarAniversario enviarAniversario;
    private final EnviarImediato enviarImediato;
    private final EnviarProgramado enviarProgramado;

    public EnvioController(EnviarAniversario enviarAniversario, EnviarImediato enviarImediato, EnviarProgramado enviarProgramado) {
        this.enviarAniversario = enviarAniversario;
        this.enviarImediato = enviarImediato;
        this.enviarProgramado = enviarProgramado;
    }

    // @GetMapping("/aniversario")
    // public ResponseEntity<List<Mensagem>> enviarAniversario() {
    //     return ResponseEntity.status(200).body(enviarAniversario.executar());
    // }

    // @PostMapping("/imediato")
    // public ResponseEntity<List<EnvioResponse>> enviarImediato(@RequestBody EnvioRequest request) {
    //     return ResponseEntity.status(200).body(enviarImediato.executar(request));
    // }

     // @GetMapping("/programado")
     // public ResponseEntity<List<EnvioResponse>> enviarProgramado() {
     //     return ResponseEntity.status(200).body(enviarProgramado.executar());
     // }

}
