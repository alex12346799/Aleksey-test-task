package com.example.alexeyhvantesttask.lalafo.service;
import com.example.alexeyhvantesttask.lalafo.model.Post;
import lombok.RequiredArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;
import org.jsoup.nodes.Document;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class LalafoService {
    private final CacheService cacheService;
    @Value("${app.lalafo.base-url}")
    private String baseUrl;

    @Value("${app.lalafo.pages-to-scan}")
    private int pagesToScan;


    @Value("${app.lalafo.max-items}")
    private int maxItems;


    @Value("${app.lalafo.delay-ms}")
    private long delayMs;


    @Value("${app.lalafo.timeout-ms}")
    private int timeoutMs;



    public List<Post> getPosts() {
        List<Post> cached = cacheService.getCache();
        if (cached != null) {
            log.info("Загружаем объявления из кэша.");
            return cached;
        }
        List<Post> posts = new ArrayList<>();

            for (int page = 1; page <= pagesToScan && posts.size() < maxItems; page++) {
                try {
                    String url = baseUrl + "?page=" + page;
                    log.info("Загружаем страницу {}", url);

                    Document doc = Jsoup.connect(url)
                            .userAgent("Mozilla/5.0 (compatible; AlexeyHvanBot/1.0)")
                            .timeout(timeoutMs)
                            .get();

                    Elements cards = doc.select("a[itemprop='url']");
                    for (Element card : cards) {
                        if (posts.size() >= maxItems) break;

                        String title = card.select("h3").text();
                        String price = card.select("meta[itemprop='price']").attr("content");
                        String imageUrl = card.select("img").attr("src");
                        String city = card.select(".location").text();
                        String date = card.select(".date").text();
                        String link = card.absUrl("href");


                        if (!title.isBlank()) {
                            Post post = new Post();
                            post.setTitle(title);
                            post.setPrice(price.isBlank() ? "—" : price);
                            post.setCity(city.isBlank() ? "—" : city);
                            post.setCreatedDate(date.isBlank() ? "—" : date);
                            post.setImageUrl(imageUrl);
                            post.setLink(link);

                            posts.add(post);
                        }
                    }

                    Thread.sleep(delayMs);

                } catch (Exception e) {
                    log.error("Ошибка при загрузке страницы {}: {}", page, e.getMessage());
                }
            }

        cacheService.saveCache(posts);
        log.info("Парсинг завершён. Собрано {} объявлений", posts.size());

        return posts;
    }
}