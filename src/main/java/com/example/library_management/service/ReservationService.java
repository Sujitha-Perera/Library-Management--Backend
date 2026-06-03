package com.example.library_management.service;

import com.example.library_management.dto.ReservationRequest;
import com.example.library_management.entity.*;
import com.example.library_management.repository.BookRepository;
import com.example.library_management.repository.ReservationRepository;
import com.example.library_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;

    public String reserveBook(
            ReservationRequest request,
            String email
    ) {

        // Validate reservation period
        if (!List.of(7, 14, 21).contains(request.getDays())) {
            throw new RuntimeException(
                    "Reservation period must be 7, 14 or 21 days"
            );
        }

        // Find book
        Book book = bookRepo.findById(request.getBookId())
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        // Check availability
        if (book.getStatus() != BookStatus.AVAILABLE) {
            throw new RuntimeException(
                    "Book is not available"
            );
        }

        // Find logged-in user
        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // Create reservation
        Reservation reservation = new Reservation();

        reservation.setUser(user);
        reservation.setBook(book);
        reservation.setReservationDate(LocalDate.now());

        reservation.setDueDate(
                LocalDate.now().plusDays(request.getDays())
        );

        reservation.setStatus(
                ReservationStatus.ACTIVE
        );

        reservationRepo.save(reservation);

        // Update book status
        book.setStatus(BookStatus.RESERVED);
        bookRepo.save(book);

        return "Book reserved successfully";
    }

    public List<Reservation> getMyReservations(String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return reservationRepo.findByUser(user);
    }

    public String returnBook(Long reservationId) {

        Reservation reservation = reservationRepo.findById(reservationId)
                .orElseThrow(() ->
                        new RuntimeException("Reservation not found"));

        reservation.setStatus(
                ReservationStatus.RETURNED
        );

        reservationRepo.save(reservation);

        Book book = reservation.getBook();
        book.setStatus(BookStatus.AVAILABLE);

        bookRepo.save(book);

        return "Book returned successfully";
    }
}