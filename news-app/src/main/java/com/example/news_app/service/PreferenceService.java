package com.example.news_app.service;

import com.example.news_app.dto.PreferenceDto;
import com.example.news_app.exception.ResourceNotFoundException;
import com.example.news_app.model.Preference;
import com.example.news_app.model.User;
import com.example.news_app.repository.PreferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PreferenceService {

    private final PreferenceRepository preferenceRepository;

    public PreferenceDto getPreferences() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Preference preference = preferenceRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Preferences not found"));

        return PreferenceDto.builder()
                .country(preference.getCountry())
                .language(preference.getLanguage())
                .categories(preference.getCategories())
                .sources(preference.getSources())
                .build();
    }

    public void updatePreferences(PreferenceDto preferenceDto) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Preference preference = preferenceRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Preferences not found"));

        preference.setCountry(preferenceDto.getCountry());
        preference.setLanguage(preferenceDto.getLanguage());
        preference.setCategories(preferenceDto.getCategories());
        preference.setSources(preferenceDto.getSources());

        preferenceRepository.save(preference);
    }
}