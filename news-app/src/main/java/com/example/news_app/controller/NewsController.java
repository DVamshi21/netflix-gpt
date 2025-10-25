package com.example.news_app.controller;

import com.example.news_app.dto.NewsResponse;
import com.example.news_app.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping
    public CompletableFuture<ResponseEntity<List<NewsResponse>>> getNews() {
        return newsService.getNews()
                .thenApply(ResponseEntity::ok);
    }
}
