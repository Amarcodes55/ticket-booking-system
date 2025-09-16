package com.ticketbooking.repository;
import com.ticketbooking.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TheatreRepository extends JpaRepository<Theatre, Long> {
}