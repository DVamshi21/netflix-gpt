package com.example.news_app.controller;

import com.example.news_app.dto.AuthRequest;
import com.example.news_app.dto.AuthResponse;
import com.example.news_app.dto.UserDto;
import com.example.news_app.security.JwtService;
import com.example.news_app.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody UserDto userDto) {
        userService.register(userDto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest authRequest) {
        userService.authenticate(authRequest.getEmail(), authRequest.getPassword());


        UserDetails userDetails = userService.loadUserByUsername(authRequest.getEmail());
        String token = jwtService.generateToken(userDetails);
       
        return ResponseEntity.ok(AuthResponse.builder().token(token).build());
    }
}