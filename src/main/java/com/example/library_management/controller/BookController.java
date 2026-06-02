package com.example.library_management.controller;

import com.example.library_management.dto.BookRequest;
import com.example.library_management.dto.BookResponse;
import com.example.library_management.entity.BookStatus;
import com.example.library_management.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/books")
@RequiredArgsConstructor
@PreAuthorize("hasRole('LIBRARIAN')")
public class BookController {

    private final BookService service;

    @PostMapping
    public BookResponse create(@RequestBody BookRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Long id,
                               @RequestBody BookRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Book deleted successfully";
    }

    @GetMapping
    public List<BookResponse> getAll() {
        return service.getAll();
    }

    @PatchMapping("/{id}/status")
    public BookResponse updateStatus(@PathVariable Long id,
                                     @RequestParam BookStatus status) {
        return service.updateStatus(id, status);
    }
}
