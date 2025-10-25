package com.example.news_app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.news_app.model.User;
import com.example.news_app.service.UserService;

@Configuration
public class SecurityBeansConfig {

    @Bean  
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

     @Bean
    public AuthenticationProvider authenticationProvider(UserService userService, PasswordEncoder paswordEncoder) {
        // Create a DaoAuthenticationProvider and set the UserDetailsService and PasswordEncoder
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userService);
        authProvider.setPasswordEncoder(paswordEncoder);
        return authProvider;
    }

    
}
