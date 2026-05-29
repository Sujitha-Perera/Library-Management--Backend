package com.example.library_management.dto;

import com.example.library_management.entity.Role;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {

    private Integer id;
    private String email;
    private Role role;
    private boolean isBlacklisted;
    private LocalDateTime createdAt;
}