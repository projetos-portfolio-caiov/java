package telegram.messager.backend.infraestructure.telegram;

import it.tdlight.Init;
import it.tdlight.client.APIToken;
import it.tdlight.client.AuthenticationSupplier;
import it.tdlight.client.SimpleTelegramClient;
import it.tdlight.client.SimpleTelegramClientFactory;
import it.tdlight.client.TDLibSettings;
import it.tdlight.jni.TdApi;
import it.tdlight.util.UnsupportedNativeLibraryException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Slf4j
@Configuration
@RequiredArgsConstructor
@ConditionalOnProperty(name = "telegram.enabled", havingValue = "true", matchIfMissing = false)
public class TdLightConfig {

    private final TelegramProperties properties;

    /**
     * Future completada pelo endpoint POST /telegram/auth-code
     * quando o Telegram pede o código OTP.
     */
    private final CompletableFuture<String> authCodeFuture = new CompletableFuture<>();

    /**
     * Future completada pelo endpoint POST /telegram/auth-password
     * quando a conta tem verificação em duas etapas ativa.
     */
    private final CompletableFuture<String> authPasswordFuture = new CompletableFuture<>();

    @Bean
    public CompletableFuture<String> telegramAuthCodeFuture() {
        return authCodeFuture;
    }

    @Bean
    public CompletableFuture<String> telegramAuthPasswordFuture() {
        return authPasswordFuture;
    }

    @Bean
    public SimpleTelegramClient telegramClient() throws UnsupportedNativeLibraryException {
        System.setProperty("tdlight.native.workdir", "/tmp/tdlight");
        System.setProperty("java.io.tmpdir", "/tmp/tdlight");

        Init.init();

        Path sessionPath = Paths.get(properties.getSessionPath());

        APIToken apiToken = new APIToken(
                properties.getApiId(),
                properties.getApiHash()
        );

        TDLibSettings settings = TDLibSettings.create(apiToken);
        settings.setDatabaseDirectoryPath(sessionPath);
        settings.setDownloadedFilesDirectoryPath(sessionPath.resolve("downloads"));
        settings.setFileDatabaseEnabled(true);
        settings.setChatInfoDatabaseEnabled(true);
        settings.setMessageDatabaseEnabled(true);
        settings.setUseTestDatacenter(false);

        SimpleTelegramClientFactory factory = new SimpleTelegramClientFactory();

        SimpleTelegramClient client = factory.builder(settings)
                // user(String phone) — apenas o telefone nesta versão da API
                .build(AuthenticationSupplier.user(properties.getPhone()));

        // Handler que intercepta os estados de autenticação
        client.addUpdateHandler(TdApi.UpdateAuthorizationState.class, update -> {
            TdApi.AuthorizationState state = update.authorizationState;

            if (state instanceof TdApi.AuthorizationStateWaitCode) {
                // Telegram enviou SMS/notificação — aguarda o código via endpoint HTTP
                log.warn("========================================================");
                log.warn("TELEGRAM: aguardando código OTP.");
                log.warn("Envie: POST http://localhost:8081/telegram/auth-code");
                log.warn("Body:  {{\"code\": \"12345\"}}");
                log.warn("========================================================");

                try {
                    String code = authCodeFuture.get(10, TimeUnit.MINUTES);
                    client.send(new TdApi.CheckAuthenticationCode(code), result -> {
                        if (result.isError()) {
                            log.error("Código OTP inválido: {}", result.getError().message);
                        } else {
                            log.info("Código OTP aceito com sucesso.");
                        }
                    });
                } catch (Exception e) {
                    log.error("Timeout ou erro aguardando código OTP: {}", e.getMessage());
                }

            } else if (state instanceof TdApi.AuthorizationStateWaitPassword) {
                // Conta tem 2FA ativo
                log.warn("========================================================");
                log.warn("TELEGRAM: aguardando senha 2FA.");
                log.warn("Envie: POST http://localhost:8081/telegram/auth-password");
                log.warn("Body:  {{\"password\": \"sua_senha\"}}");
                log.warn("========================================================");

                try {
                    String password = authPasswordFuture.get(10, TimeUnit.MINUTES);
                    client.send(new TdApi.CheckAuthenticationPassword(password), result -> {
                        if (result.isError()) {
                            log.error("Senha 2FA inválida: {}", result.getError().message);
                        } else {
                            log.info("Senha 2FA aceita com sucesso.");
                        }
                    });
                } catch (Exception e) {
                    log.error("Timeout ou erro aguardando senha 2FA: {}", e.getMessage());
                }

            } else if (state instanceof TdApi.AuthorizationStateReady) {
                log.info("Sessão Telegram autenticada e pronta.");

            } else if (state instanceof TdApi.AuthorizationStateClosed) {
                log.warn("Sessão Telegram encerrada.");
            }
        });

        return client;
    }
}