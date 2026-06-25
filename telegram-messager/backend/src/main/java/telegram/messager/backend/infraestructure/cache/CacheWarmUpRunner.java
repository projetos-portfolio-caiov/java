package telegram.messager.backend.infraestructure.cache;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import telegram.messager.backend.infraestructure.telegram.TelegramContactService;
import telegram.messager.backend.core.repository.cliente.ClienteQueryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
@RequiredArgsConstructor
public class CacheWarmUpRunner implements CommandLineRunner {

    private final ClienteQueryRepository clienteRepository;
    private final TelegramContactService telegramContactService;
    private final ChatCacheService cache;

    private static final long INTERVAL_MS = 20_000;

    private static final long ERROR_BACKOFF_MS = 30_000;

    @Override
    public void run(String... args) {

        List<String> phones = clienteRepository.findAll()
                .stream()
                .map(c -> c.getTelefone().getValue())
                .distinct()
                .toList();

        log.info("[CACHE] iniciando warmup total={}", phones.size());

        // ✅ FIX: roda em thread separada para não segurar o startup
        Thread warmUpThread = new Thread(() -> {
            int ok = 0, skipped = 0, errors = 0;

            for (String phone : phones) {

                // ✅ FIX: skip se já está no cache (idempotente em restarts)
                if (cache.contains(phone)) {
                    skipped++;
                    continue;
                }

                try {
                    Long chatId = telegramContactService.resolve(phone).join();

                    if (chatId != null) {
                        log.info("[CACHE][WARMUP] resolvido {} -> {}", phone, chatId);
                        ok++;
                    } else {
                        log.warn("[CACHE][WARMUP] telefone não encontrado no Telegram: {}", phone);
                        errors++;
                    }

                    // ✅ FIX: intervalo entre chamadas para não causar FLOOD_WAIT
                    Thread.sleep(INTERVAL_MS);

                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    log.warn("[CACHE][WARMUP] interrompido");
                    break;
                } catch (Exception e) {
                    log.error("[CACHE][WARMUP][ERROR] phone={}", phone, e);
                    errors++;
                    try {
                        Thread.sleep(ERROR_BACKOFF_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }

            log.info("[CACHE] warmup finalizado ok={} skipped={} errors={}", ok, skipped, errors);

        }, "cache-warmup");

        warmUpThread.setDaemon(true);
        warmUpThread.start();
    }
}