package com.example.alexeyhvantesttask.lalafo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class LalafoService {
    private final CacheManager cacheManager;

    @Value("${app.lalafo.base-url}")
    private String baseUrl;

    @Value("${app.lalafo.pages-to-scan}")
    private int pagesToScan;


    @Value("${app.lalafo.max-items}")
    private int maxItems;
}
