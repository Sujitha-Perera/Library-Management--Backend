package com.example.library_management.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserProfileResponse {

    private Integer id;
    private String email;
    private String role;
    private boolean active;
    private boolean blacklisted;
}