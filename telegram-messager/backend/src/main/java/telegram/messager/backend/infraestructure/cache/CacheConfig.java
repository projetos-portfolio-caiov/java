package telegram.messager.backend.infraestructure.cache;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class CacheConfig {

    @Bean
    public Cache<String, Long> chatIdCache() {

        return Caffeine.newBuilder()
                .maximumSize(5_000)
                .expireAfterWrite(Duration.ofDays(7))
                .recordStats()
                .build();
    }
}