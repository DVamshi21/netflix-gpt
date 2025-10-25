package com.example.news_app.repository;

import java.lang.StackWalker.Option;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.news_app.model.Preference;
import com.example.news_app.model.User;

public interface PreferenceRepository extends JpaRepository<Preference, Integer> {
   



    Optional<Preference> findByUser(User user);
    
}
