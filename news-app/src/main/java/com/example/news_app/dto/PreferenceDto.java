package com.example.news_app.dto;

import java.util.List;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class PreferenceDto {
    private String country;
    private String language;
    @Size(max=5, message="Max 5 categories allowed")
    private List<String> categories;
    @Size(max=5, message="Max 5 sources allowed")
    private List<String> sources;
    
}
