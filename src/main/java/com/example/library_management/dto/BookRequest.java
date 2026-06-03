package com.example.library_management.dto;

import lombok.Data;

@Data
public class BookRequest {
    private String title;
    private String author;
    private String isbn;
    private String genre;        
    private String language;     
    private String coverImageUrl;
    private String status;      
    private Long categoryId;
}