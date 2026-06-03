package com.example.library_management.repository;

import com.example.library_management.entity.Reservation;
import com.example.library_management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUser(User user);
}