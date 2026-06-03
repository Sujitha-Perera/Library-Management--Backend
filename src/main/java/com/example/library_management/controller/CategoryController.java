package com.example.library_management.controller;

import com.example.library_management.dto.CategoryRequest;
import com.example.library_management.dto.CategoryResponse;
import com.example.library_management.entity.Category;
import com.example.library_management.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/categories")
@RequiredArgsConstructor
@PreAuthorize("hasRole('LIBRARIAN')")
public class CategoryController {

    private final CategoryRepository repo;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CategoryRequest request) {

        // Check if category already exists
        if (repo.existsByName(request.getName())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Category already exists");
        }

        Category category = new Category();
        category.setName(request.getName());

        Category saved = repo.save(category);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CategoryResponse.builder()
                        .id(saved.getId())
                        .name(saved.getName())
                        .build());
    }

    @GetMapping
    public List<CategoryResponse> getAll() {
        return repo.findAll()
                .stream()
                .map(c -> CategoryResponse.builder()
                        .id(c.getId())
                        .name(c.getName())
                        .build())
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "Category deleted";
    }
}