package com.weatherjobrecommender.minisaas.service;

import com.weatherjobrecommender.minisaas.entity.UserEntity;
import com.weatherjobrecommender.minisaas.model.enums.Role;
import com.weatherjobrecommender.minisaas.model.request.LoginRequest;
import com.weatherjobrecommender.minisaas.model.request.RefreshTokenRequest;
import com.weatherjobrecommender.minisaas.model.request.UserRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.model.response.AuthResponse;
import com.weatherjobrecommender.minisaas.model.response.UserResponse;
import com.weatherjobrecommender.minisaas.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public ApiResponse register(UserRequest request) {
        log.info("Action.register.start for email: {}", request.getEmail());

        try {
            // Validation
            if (request.getEmail() == null || request.getPassword() == null) {
                return new ApiResponse(null, "400");
            }

            // Email mövcudluğunu yoxla
            if (userRepository.existsByEmail(request.getEmail())) {
                log.error("Email already exists: {}", request.getEmail());
                return new ApiResponse(null, "400");
            }

            // Şifrəni encode et
            String encodedPassword = passwordEncoder.encode(request.getPassword());

            // User yarat
            UserEntity user = new UserEntity();
            user.setEmail(request.getEmail());
            user.setPassword(encodedPassword);
            user.setFullName(request.getFullName());
            user.setRole(request.getRole() != null ? request.getRole() : Role.EMPLOYEE);
            user.setActive(true);

            userRepository.save(user);

            // Token yarat
            String jwtToken = jwtService.generateToken(user);

            Map<String, Object> responseData = new HashMap<>();
            responseData.put("token", jwtToken);
            responseData.put("id", user.getId());
            responseData.put("name", user.getFullName());
            responseData.put("email", user.getEmail());
            responseData.put("role", user.getRole().name());
            responseData.put("active", user.isActive());

            log.info("Action.register.success for email: {}", request.getEmail());

            return new ApiResponse(responseData, "200");

        } catch (Exception e) {
            log.error("Action.register.error for email: {}", request.getEmail(), e);
            return new ApiResponse(null,"500");
        }
    }

    public ApiResponse login(LoginRequest request) {
        log.info("Action.login.start for email: {}", request.getEmail());

        try {
            // Validation
            if (request.getEmail() == null || request.getPassword() == null) {
                return new ApiResponse("400", null);
            }

            // Spring Security ilə autentifikasiya
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            UserEntity user = (UserEntity) authentication.getPrincipal();

            String jwtToken = jwtService.generateToken(user);

            Map<String, Object> responseData = new HashMap<>();
            responseData.put("token", jwtToken);
            responseData.put("id", user.getId());
            responseData.put("name", user.getFullName());
            responseData.put("email", user.getEmail());
            responseData.put("role", user.getRole().name());
            responseData.put("active", user.isActive());

            log.info("Action.login.success for email: {}", request.getEmail());

            return new ApiResponse(responseData, "200");

        } catch (Exception e) {
            log.error("Action.login.error for email: {}: {}", request.getEmail(), e.getMessage());
            return new ApiResponse(null,  "401");
        }
    }


    public AuthResponse refreshToken(RefreshTokenRequest request) {
        try {
            String refreshToken = request.getRefreshToken();

            if (!jwtService.isRefreshTokenValid(refreshToken)) {
                throw new RuntimeException("Invalid or expired refresh token");
            }

            String email = jwtService.extractUsername(refreshToken);
            UserEntity user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String accessToken = jwtService.generateToken(user);
            String newRefreshToken = jwtService.generateRefreshToken(user);

            return new AuthResponse(accessToken, newRefreshToken);

        } catch (Exception e) {
            throw new RuntimeException("Token refresh failed: " + e.getMessage());
        }
    }

    public ApiResponse refreshToken(String authHeader) {
        try {
            // Validation
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return new ApiResponse("400");
            }

            String token = authHeader.substring(7);
            String userEmail = jwtService.extractUsername(token);

            if (userEmail != null) {
                Optional<UserEntity> userOptional = userRepository.findByEmail(userEmail);
                if (userOptional.isEmpty()) {
                    return new ApiResponse("404");
                }

                UserEntity user = userOptional.get();

                if (jwtService.isTokenValid(token, user)) {
                    String newToken = jwtService.generateToken(user);

                    UserResponse userResponse = new UserResponse();
                    userResponse.setId(user.getId());
                    userResponse.setFullName(user.getFullName());
                    userResponse.setEmail(user.getEmail());
                    userResponse.setRole(user.getRole());
                    userResponse.setActive(user.isActive());
                    userResponse.setAccessToken(newToken);

                    return new ApiResponse(userResponse);
                }
            }

            return new ApiResponse("401");

        } catch (Exception e) {
            return new ApiResponse("500");
        }
    }

    public ApiResponse logout(String authHeader) {
        try {
            // JWT stateless olduğu üçün sadəcə client tərəfdə tokeni silmək kifayətdir
            return new ApiResponse("200");

        } catch (Exception e) {
            return new ApiResponse("500");
        }
    }

    public ApiResponse getCurrentUser(String authHeader) {
        try {
            String token = jwtService.extractTokenFromHeader(authHeader);
            if (token == null) {
                return new ApiResponse("Token not provided");
            }

            String username = jwtService.extractUsername(token);
            Optional<UserEntity> userOptional = userRepository.findByEmail(username);

            if (userOptional.isEmpty()) {
                return new  ApiResponse("User not found");
            }

            UserEntity user = userOptional.get();
            Map<String, Object> userData = new HashMap<>();
            userData.put("id", user.getId());
            userData.put("email", user.getEmail());
            userData.put("fulName", user.getFullName());;
            userData.put("role", user.getRole());

            return new ApiResponse(userData);
        } catch (Exception e) {
            return new ApiResponse("Error retrieving user data: " + e.getMessage());
        }
    }

    public AuthResponse createTokensForUser(String email) {
        UserEntity userEntity = userRepository.findSimpleByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(userEntity);
        String refreshToken = jwtService.generateRefreshToken(userEntity);

        return new AuthResponse(token, refreshToken);
    }
}
