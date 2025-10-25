package com.example.news_app.exception;

public class NewsApiException extends RuntimeException {
    public NewsApiException(String message) {
        super(message);
    }
}