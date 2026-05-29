package com.example.library_management.service;

import com.example.library_management.dto.*;
import com.example.library_management.entity.*;
import com.example.library_management.repository.UserRepository;
import com.example.library_management.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    // SIGNUP FIXED
    public AuthResponse signup(SignupRequest req) {

        if (repo.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .email(req.getEmail())
                .password(encoder.encode(req.getPassword()))
                .role(Role.valueOf(req.getRole().toUpperCase()))
                .isBlacklisted(false)
                .createdAt(LocalDateTime.now())
                .build();

        User savedUser = repo.save(user);

        UserResponse userResponse = mapToUserResponse(savedUser);

        return AuthResponse.builder()
                .message("User registered successfully")
                .user(userResponse)
                .build();
    }

    // LOGIN FIXED
    public AuthResponse login(LoginRequest req) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getEmail(),
                        req.getPassword()
                )
        );

        User user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return AuthResponse.builder()
                .message("Login successful")
                .token(token)
                .user(mapToUserResponse(user))
                .build();
    }

    // helper method
    private UserResponse mapToUserResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .isBlacklisted(user.isBlacklisted())
                .createdAt(user.getCreatedAt())
                .build();
    }
}