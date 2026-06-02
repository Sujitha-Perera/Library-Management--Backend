package com.example.library_management.controller;

import com.example.library_management.entity.User;
import com.example.library_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('LIBRARIAN')")
public class UserAdminController {

    private final UserRepository repo;

    @GetMapping
    public List<User> getAll() {
        return repo.findAll();
    }

    @PatchMapping("/{id}/blacklist")
    public User blacklist(@PathVariable Integer id) {

        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBlacklisted(true);
        user.setActive(false);

        return repo.save(user);
    }

    @PatchMapping("/{id}/activate")
    public User activate(@PathVariable Integer id) {

        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBlacklisted(false);
        user.setActive(true);

        return repo.save(user);
    }
}