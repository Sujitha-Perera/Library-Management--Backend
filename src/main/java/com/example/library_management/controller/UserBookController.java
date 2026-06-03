package com.example.library_management.controller;

import com.example.library_management.dto.BookResponse;
import com.example.library_management.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@PreAuthorize("hasRole('USER')")
public class UserBookController {

    private final BookService service;

    @GetMapping
    public List<BookResponse> getBooks(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String language,
            @RequestParam(required = false) String search
    ) {
        return service.searchBooks(
                category,
                author,
                genre,
                language,
                search
        );
    }
}