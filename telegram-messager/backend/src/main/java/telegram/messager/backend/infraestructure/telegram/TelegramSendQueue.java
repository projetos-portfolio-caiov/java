package telegram.messager.backend.infraestructure.telegram;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Component
public class TelegramSendQueue {

    private static final long MIN_INTERVAL_MS = 60_000;
    private static final int MAX_QUEUE_SIZE = 500;

    private final BlockingQueue<Runnable> queue =
            new LinkedBlockingQueue<>(MAX_QUEUE_SIZE);

    private final ExecutorService worker =
            Executors.newSingleThreadExecutor();

    private final AtomicLong lastSendTime = new AtomicLong(0);

    private volatile long floodWaitUntil = 0;

    @PostConstruct
    public void start() {

        worker.submit(() -> {

            while (!Thread.currentThread().isInterrupted()) {

                try {
                    Runnable task = queue.poll(5, TimeUnit.SECONDS);
                    if (task == null) continue;

                    waitFloodIfNeeded();
                    waitRateLimit();

                    task.run();
                    lastSendTime.set(System.currentTimeMillis());

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    log.info("[TG][QUEUE] finalizado");
                    break;

                } catch (Exception e) {
                    log.error("[TG][QUEUE_ERROR]", e);
                }
            }
        });
    }

    private void waitFloodIfNeeded() throws InterruptedException {
        long remaining = floodWaitUntil - System.currentTimeMillis();
        if (remaining > 0) {
            log.warn("[TG][FLOOD_WAIT] aguardando {}ms", remaining);
            Thread.sleep(remaining);
        }
    }

    private void waitRateLimit() throws InterruptedException {
        long elapsed = System.currentTimeMillis() - lastSendTime.get();
        long wait = MIN_INTERVAL_MS - elapsed;
        if (wait > 0) {
            Thread.sleep(wait);
        }
    }

    public boolean enqueue(Runnable task) {
        boolean ok = queue.offer(task);
        if (!ok) {
            log.warn("[TG][QUEUE_FULL] fila cheia");
        }
        return ok;
    }

    public void notifyFloodWait(int seconds) {
        floodWaitUntil = System.currentTimeMillis() + (seconds + 2L) * 1000;
        log.warn("[TG][FLOOD_WAIT] pausando {}s", seconds);
    }
}