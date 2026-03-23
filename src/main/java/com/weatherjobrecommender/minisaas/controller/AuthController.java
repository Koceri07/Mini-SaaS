package com.weatherjobrecommender.minisaas.controller;


import com.weatherjobrecommender.minisaas.model.request.LoginRequest;
import com.weatherjobrecommender.minisaas.model.request.RefreshTokenRequest;
import com.weatherjobrecommender.minisaas.model.request.UserRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.model.response.AuthResponse;
import com.weatherjobrecommender.minisaas.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse register(@Valid @RequestBody UserRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public ApiResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/refresh-token")
    public ApiResponse refreshToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        return authService.refreshToken(authHeader);
    }

    @GetMapping("/me")
    public ApiResponse getCurrentUser(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        return authService.getCurrentUser(authHeader);
    }

    @PostMapping("/logout")
    public ApiResponse logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        return authService.logout(authHeader);
    }


    @PostMapping("/get/access-token")
    public AuthResponse getAccessToken(@RequestBody String email) {
        return authService.createTokensForUser(email);
    }

    @PostMapping("/get/refresh-token")
    public AuthResponse getRefreshToken(@Valid @RequestBody RefreshTokenRequest refreshTokenRequest) {
        return authService.refreshToken(refreshTokenRequest);
    }
}
