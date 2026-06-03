package com.example.library_management.controller;

import com.example.library_management.dto.ReservationRequest;
import com.example.library_management.entity.Reservation;
import com.example.library_management.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/reservations")
@RequiredArgsConstructor
@PreAuthorize("hasRole('USER')")
public class ReservationController {

    private final ReservationService reservationService;

    // Reserve a book
    @PostMapping
    public String reserveBook(
            @RequestBody ReservationRequest request,
            Authentication authentication
    ) {

        return reservationService.reserveBook(
                request,
                authentication.getName()
        );
    }

    // View my reservations
    @GetMapping
    public List<Reservation> getMyReservations(
            Authentication authentication
    ) {

        return reservationService.getMyReservations(
                authentication.getName()
        );
    }

    // Return a reserved book
    @PatchMapping("/{reservationId}/return")
    public String returnBook(
            @PathVariable Long reservationId
    ) {

        return reservationService.returnBook(
                reservationId
        );
    }
}