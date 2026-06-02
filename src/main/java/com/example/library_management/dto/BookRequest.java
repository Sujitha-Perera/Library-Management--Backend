package com.example.library_management.dto;

import lombok.Data;

@Data
public class BookRequest {
    private String title;
    private String author;
    private String isbn;
    private String coverImageUrl;
    private Long categoryId;
}