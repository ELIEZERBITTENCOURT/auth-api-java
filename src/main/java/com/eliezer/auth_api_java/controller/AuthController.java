package com.eliezer.auth_api_java.controller;

import com.eliezer.auth_api_java.dto.AuthResponse;
import com.eliezer.auth_api_java.dto.LoginDTO;
import com.eliezer.auth_api_java.entity.User;
import com.eliezer.auth_api_java.service.AuthService;
import com.eliezer.auth_api_java.service.JwtService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        return ResponseEntity.ok(authService.register(user));
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody Map<String, String> body) {

        String refreshToken = body.get("refreshToken");

        if (refreshToken == null) {
            return ResponseEntity.badRequest().body("Refresh token ausente");
        }

        String email = jwtService.extractEmail(refreshToken);

        User user = authService.findByEmail(email);

        String newAccess = jwtService.generateToken(
                user.getEmail(),
                user.getRole().name(),
                user.getName());

        return ResponseEntity.ok(Map.of("accessToken", newAccess));
    }

}
