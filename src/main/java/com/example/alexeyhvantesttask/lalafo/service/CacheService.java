package com.example.alexeyhvantesttask.lalafo.service;

import com.example.alexeyhvantesttask.lalafo.model.Post;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CacheService {

    private List<Post> posts;
    private long lastUpdateTime;
    private final long cacheTimeMillis = 15 * 60 * 1000;

    public List<Post> getCache() {
        try {
            if (posts == null) {
                return null;
            }
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastUpdateTime > cacheTimeMillis) {
                log.info("Кэш устарел — прошло больше 15 минут.");
                return null;
            }
            log.info("Возвращаем данные из кэша. Постов: {}", posts.size());
            return posts;
        } catch (Exception e) {
            log.error("Ошибка при получении кэша: {}", e.getMessage());
            return null;
        }
    }

    public void saveCache(List<Post> newPosts) {
        try {
            this.posts = newPosts;
            this.lastUpdateTime = System.currentTimeMillis();
            log.info("Кэш обновлён. Сохранено постов: {}", newPosts.size());
        } catch (Exception e) {
            log.error("Ошибка при сохранении кэша: {}", e.getMessage());
        }
    }
}
