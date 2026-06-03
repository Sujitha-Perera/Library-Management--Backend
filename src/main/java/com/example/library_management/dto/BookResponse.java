package com.example.library_management.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private String genre;        
    private String language;   
    private String coverImageUrl;
    private String status;
    private String categoryName;
}