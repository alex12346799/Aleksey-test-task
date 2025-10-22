package com.example.alexeyhvantesttask.lalafo.service;

import com.example.alexeyhvantesttask.lalafo.model.Post;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CacheService {

    private List<Post> posts;
    private long lastUpdateTime;

    @Value("${app.lalafo.cache-ttl-min}")
    private long cacheTtlMin;

    public List<Post> getCache() {
        try {
            if (posts == null) return null;

            long currentTime = System.currentTimeMillis();
            long cacheTimeMillis = cacheTtlMin * 60 * 1000;

            if (currentTime - lastUpdateTime > cacheTimeMillis) {
                log.info("Кэш устарел, прошло более {} мин.", cacheTtlMin);
                return null;
            }

            log.info("Объявления получены из кэша: {}", posts.size());
            return posts;

        } catch (Exception e) {
            log.error("Кэш обновлён — сохранено {} постов.", e.getMessage());
            return null;
        }
    }

    public void saveCache(List<Post> newPosts) {
        try {
            this.posts = newPosts;
            this.lastUpdateTime = System.currentTimeMillis();
            log.info("Кэш обновлён. Сохранено объявлений: {}", newPosts.size());
        } catch (Exception e) {
            log.error("Ошибка при сохранении кэша: {}", e.getMessage());
        }
    }
}