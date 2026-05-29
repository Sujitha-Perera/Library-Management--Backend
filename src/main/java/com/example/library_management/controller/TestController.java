package com.example.library_management.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/public")
    public String publicApi() {
        return "Public API (no login needed)";
    }

    @GetMapping("/user")
    public String userApi() {
        return "User API (login required)";
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @GetMapping("/admin")
    public String adminApi() {
        return "Admin API (LIBRARIAN only)";
    }
}
