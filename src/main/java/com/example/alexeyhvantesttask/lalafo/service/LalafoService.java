package com.example.alexeyhvantesttask.lalafo.service;
import com.example.alexeyhvantesttask.lalafo.model.Post;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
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
        if (cached != null && !cached.isEmpty()) {
            log.info("Из кэша: {}", cached.size());
            return cached;
        }

        List<Post> posts = new ArrayList<>();

        for (int page = 1; page <= pagesToScan && posts.size() < maxItems; page++) {
            try {
                String url = baseUrl + "?page=" + page;

                Document doc = Jsoup.connect(url)
                        .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/125.0 Safari/537.36")
                        .referrer("https://lalafo.kg/")
                        .timeout(timeoutMs)
                        .get();

                List<Element> ads = doc.select("article");
                if (ads.isEmpty()) continue;

                for (Element ad : ads) {
                    if (posts.size() >= maxItems) break;

                    Post p = new Post();
                    p.setImageUrl(getImage(ad));
                    p.setTitle(getTitle(ad));
                    p.setPrice(getPrice(ad));
                    p.setLink(getLink(ad));
                    p.setCity("Бишкек");
                    p.setCreatedDate(getDate(ad));

                    posts.add(p);
                }

                Thread.sleep(delayMs);
            } catch (Exception e) {
                log.error("Ошибка на странице {}: {}", page, e.getMessage());
            }
        }

        cacheService.saveCache(posts);
        log.info("Собрано {}", posts.size());
        return posts;
    }

    private String getImage(Element ad) {
        String img = ad.select("img").attr("data-src");
        if (img.isBlank()) img = ad.select("img").attr("src");
        return img;
    }

    private String getTitle(Element ad) {
        String title = ad.select("img").attr("alt");
        return title.isBlank() ? ad.text() : title;
    }

    private String getPrice(Element ad) {
        String price = ad.select("p:matches((?i)KGS|сом)").text();
        return price.isBlank() ? "—" : price;
    }

    private String getLink(Element ad) {
        String link = ad.select("a").attr("href");
        return link.startsWith("http") ? link : "https://lalafo.kg" + link;
    }

    private String getDate(Element ad) {
        String date = ad.select(".ad-meta-info-default__time").text();
        return date.isBlank() ? "—" : date;
    }
}
