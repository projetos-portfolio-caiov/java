package telegram.messager.backend.infraestructure.cache;

import com.github.benmanes.caffeine.cache.Cache;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatCacheService {

    private final Cache<String, Long> chatIdCache;

    public void put(String phone, Long chatId) {
        chatIdCache.put(phone, chatId);
    }

    public Long get(String phone) {
        return chatIdCache.getIfPresent(phone);
    }

    public boolean contains(String phone) {
        return get(phone) != null;
    }
}