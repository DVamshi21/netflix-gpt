package com.example.news_app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class NewsResponse {
    private String source;
    private String title;
    private String description;
    private String url;
    private String publishedAt;


    
}
