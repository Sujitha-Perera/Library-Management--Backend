package com.example.library_management.service;

import com.example.library_management.dto.BookRequest;
import com.example.library_management.dto.BookResponse;
import com.example.library_management.entity.Book;
import com.example.library_management.entity.BookStatus;
import com.example.library_management.entity.Category;
import com.example.library_management.repository.BookRepository;
import com.example.library_management.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepo;
    private final CategoryRepository categoryRepo;

    public BookResponse create(BookRequest request) {

        Category category = categoryRepo.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setGenre(request.getGenre());
        book.setLanguage(request.getLanguage());
        book.setCoverImageUrl(request.getCoverImageUrl());
        book.setCategory(category);
        book.setStatus(BookStatus.AVAILABLE);

        return mapToResponse(bookRepo.save(book));
    }

    public BookResponse update(Long id, BookRequest request) {

        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Category category = categoryRepo.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setGenre(request.getGenre());
        book.setLanguage(request.getLanguage());
        book.setCoverImageUrl(request.getCoverImageUrl());
        book.setCategory(category);

        return mapToResponse(bookRepo.save(book));
    }

    public void delete(Long id) {

        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        bookRepo.delete(book);
    }

    public List<BookResponse> getAll() {

        return bookRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public BookResponse updateStatus(Long id, BookStatus status) {

        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setStatus(status);

        return mapToResponse(bookRepo.save(book));
    }

    private BookResponse mapToResponse(Book book) {

        return BookResponse.builder()
                .id(book.getId() == null ? null : book.getId().longValue())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .genre(book.getGenre())
                .language(book.getLanguage())
                .coverImageUrl(book.getCoverImageUrl())
                .status(book.getStatus().name())
                .categoryName(book.getCategory().getName())
                .build();
    }
        // USER SEARCH & FILTER
    public List<BookResponse> searchBooks(
            String category,
            String author,
            String genre,
            String language,
            String search
    ) {

        return bookRepo.findAll()
                .stream()
                .filter(book ->
                        category == null || category.isBlank() ||
                        book.getCategory().getName().equalsIgnoreCase(category))
                .filter(book ->
                        author == null || author.isBlank() ||
                        book.getAuthor().equalsIgnoreCase(author))
                .filter(book ->
                        genre == null || genre.isBlank() ||
                        book.getGenre().equalsIgnoreCase(genre))
                .filter(book ->
                        language == null || language.isBlank() ||
                        book.getLanguage().equalsIgnoreCase(language))
                .filter(book ->
                        search == null || search.isBlank() ||
                        book.getTitle().toLowerCase()
                                .contains(search.toLowerCase()))
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}