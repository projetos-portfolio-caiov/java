package telegram.messager.backend.infraestructure.web.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Slf4j
@RestController
@RequestMapping("/telegram")
@RequiredArgsConstructor
@ConditionalOnProperty(name = "telegram.enabled", havingValue = "true", matchIfMissing = false)
public class TelegramAuthController {

    private final CompletableFuture<String> telegramAuthCodeFuture;
    private final CompletableFuture<String> telegramAuthPasswordFuture;

    /**
     * Recebe o código OTP enviado pelo Telegram por SMS ou app.
     * Chamar uma única vez após o container logar "aguardando código OTP".
     *
     * POST /telegram/auth-code
     * Body: {"code": "12345"}
     */
    @PostMapping("/auth-code")
    public ResponseEntity<String> submitCode(@RequestBody Map<String, String> body) {
        String code = body.get("code");
        if (code == null || code.isBlank()) {
            return ResponseEntity.badRequest().body("Campo 'code' obrigatório.");
        }
        if (telegramAuthCodeFuture.isDone()) {
            return ResponseEntity.ok("Código já foi enviado anteriormente.");
        }
        telegramAuthCodeFuture.complete(code);
        log.info("Código OTP recebido via endpoint.");
        return ResponseEntity.ok("Código enviado ao TDLight.");
    }

    /**
     * Recebe a senha de verificação em duas etapas (se configurada na conta).
     *
     * POST /telegram/auth-password
     * Body: {"password": "sua_senha_2fa"}
     */
    @PostMapping("/auth-password")
    public ResponseEntity<String> submitPassword(@RequestBody Map<String, String> body) {
        String password = body.get("password");
        if (password == null || password.isBlank()) {
            return ResponseEntity.badRequest().body("Campo 'password' obrigatório.");
        }
        if (telegramAuthPasswordFuture.isDone()) {
            return ResponseEntity.ok("Senha já foi enviada anteriormente.");
        }
        telegramAuthPasswordFuture.complete(password);
        log.info("Senha 2FA recebida via endpoint.");
        return ResponseEntity.ok("Senha enviada ao TDLight.");
    }

    /**
     * Verifica o estado atual da autenticação.
     * GET /telegram/auth-status
     */
    @GetMapping("/auth-status")
    public ResponseEntity<Map<String, String>> status() {
        return ResponseEntity.ok(Map.of(
                "codigo", telegramAuthCodeFuture.isDone() ? "RECEBIDO" : "AGUARDANDO",
                "senha2fa", telegramAuthPasswordFuture.isDone() ? "RECEBIDA" : "AGUARDANDO"
        ));
    }
}