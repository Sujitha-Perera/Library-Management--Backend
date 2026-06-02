package com.example.library_management.controller;

import com.example.library_management.dto.CategoryRequest;
import com.example.library_management.dto.CategoryResponse;
import com.example.library_management.entity.Category;
import com.example.library_management.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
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
    public CategoryResponse create(@RequestBody CategoryRequest request) {

        Category category = new Category();
        category.setName(request.getName());

        Category saved = repo.save(category);

        return CategoryResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .build();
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