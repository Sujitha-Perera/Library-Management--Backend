package com.example.library_management.dto;

import lombok.Data;

@Data
public class ReservationRequest {

    private Long bookId;

    private Integer days; // 7, 14, 21
}
