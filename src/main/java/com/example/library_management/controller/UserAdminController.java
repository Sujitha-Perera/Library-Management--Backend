package com.example.library_management.controller;

import com.example.library_management.entity.User;
import com.example.library_management.entity.Role;
import com.example.library_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('LIBRARIAN')")
public class UserAdminController {

    private final UserRepository repo;

    // Get all users

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        return ResponseEntity.ok(repo.findAll());
    }

    
     //Blacklist a user - set active=false, blacklisted=true
     //User cannot access system when blacklisted
   
    @PatchMapping("/{id}/blacklist")
    public ResponseEntity<?> blacklist(@PathVariable Integer id) {
        try {
            User user = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (user.getRole().equals(Role.LIBRARIAN)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("message", "Cannot blacklist librarian account"));
            }

            user.setBlacklisted(true);
            user.setActive(false);

            User updatedUser = repo.save(user);
            return ResponseEntity.ok(Map.of(
                    "message", "User blacklisted successfully",
                    "user", updatedUser));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }


     //Activate a user - set active=true, blacklisted=false
     //User can access system again
  
    @PatchMapping("/{id}/activate")
    public ResponseEntity<?> activate(@PathVariable Integer id) {
        try {
            User user = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            user.setBlacklisted(false);
            user.setActive(true);

            User updatedUser = repo.save(user);
            return ResponseEntity.ok(Map.of(
                    "message", "User activated successfully",
                    "user", updatedUser));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}