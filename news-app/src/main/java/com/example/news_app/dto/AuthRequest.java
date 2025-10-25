package com.example.news_app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class AuthRequest {

    @NotBlank(message = "Email id is required")
    @Email(message = "Email id is not valid")
    private String email;
    @NotBlank(message = "Password is required")
    private String password;
    
}
