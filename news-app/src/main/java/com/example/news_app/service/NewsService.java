package com.example.news_app.service;

import com.example.news_app.dto.NewsResponse;
import com.example.news_app.exception.NewsApiException;
import com.example.news_app.model.Preference;
import com.example.news_app.model.User;
import com.example.news_app.repository.PreferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final WebClient webClient;
    private final PreferenceRepository preferenceRepository;

    private static final String NEWS_API_URL = "https://newsapi.org/v2/top-headlines";
    private static final String API_KEY = "YOUR_NEWS_API_KEY"; // Replace with your actual API key

    @Async
    public CompletableFuture<List<NewsResponse>> getNews() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Preference preference = preferenceRepository.findByUser(user)
                .orElseThrow(() -> new NewsApiException("Preferences not found"));

        List<CompletableFuture<List<NewsResponse>>> futures = new ArrayList<>();

        // Fetch news by categories
        if (preference.getCategories() != null && !preference.getCategories().isEmpty()) {
            for (String category : preference.getCategories()) {
                futures.add(fetchNewsByCategory(category, preference.getCountry()));
            }
        }

        // Fetch news by sources
        if (preference.getSources() != null && !preference.getSources().isEmpty()) {
            futures.add(fetchNewsBySources(String.join(",", preference.getSources())));
        }

        // Combine all results
        return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
                .thenApply(v -> futures.stream()
                        .map(CompletableFuture::join)
                        .flatMap(List::stream)
                        .toList());
    }

    private CompletableFuture<List<NewsResponse>> fetchNewsByCategory(String category, String country) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(NEWS_API_URL)
                        .queryParam("category", category)
                        .queryParam("country", country)
                        .queryParam("apiKey", API_KEY)
                        .build())
                .retrieve()
                .bodyToMono(NewsApiResponse.class)
                .onErrorResume(e -> Mono.error(new NewsApiException("Error fetching news by category")))
                .map(this::mapToNewsResponse)
                .toFuture();
    }

    private CompletableFuture<List<NewsResponse>> fetchNewsBySources(String sources) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(NEWS_API_URL)
                        .queryParam("sources", sources)
                        .queryParam("apiKey", API_KEY)
                        .build())
                .retrieve()
                .bodyToMono(NewsApiResponse.class)
                .onErrorResume(e -> Mono.error(new NewsApiException("Error fetching news by sources")))
                .map(this::mapToNewsResponse)
                .toFuture();
    }

    private List<NewsResponse> mapToNewsResponse(NewsApiResponse response) {
        return response.getArticles().stream()
                .map(article -> NewsResponse.builder()
                        .source(article.getSource().getName())
                        .title(article.getTitle())
                        .description(article.getDescription())
                        .url(article.getUrl())
                        .publishedAt(article.getPublishedAt())
                        .build())
                .toList();
    }

    // Inner class to map News API response
    private static class NewsApiResponse {
        private List<Article> articles;

        public List<Article> getArticles() {
            return articles;
        }

        public void setArticles(List<Article> articles) {
            this.articles = articles;
        }
    }

    private static class Article {
        private Source source;
        private String title;
        private String description;
        private String url;
        private String publishedAt;

        public Source getSource() {
            return source;
        }

        public String getTitle() {
            return title;
        }

        public String getDescription() {
            return description;
        }

        public String getUrl() {
            return url;
        }

        public String getPublishedAt() {
            return publishedAt;
        }
    }

    private static class Source {
        private String name;

        public String getName() {
            return name;
        }
    }
}
