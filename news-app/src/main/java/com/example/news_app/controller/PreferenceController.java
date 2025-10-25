package com.example.news_app.controller;

import com.example.news_app.dto.PreferenceDto;
import com.example.news_app.service.PreferenceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/preferences")
@RequiredArgsConstructor
public class PreferenceController {

    private final PreferenceService preferenceService;

    @GetMapping
    public ResponseEntity<PreferenceDto> getPreferences() {
        return ResponseEntity.ok(preferenceService.getPreferences());
    }

    @PutMapping
    public ResponseEntity<Void> updatePreferences(@Valid @RequestBody PreferenceDto preferenceDto) {
        preferenceService.updatePreferences(preferenceDto);
        return ResponseEntity.ok().build();
    }
}