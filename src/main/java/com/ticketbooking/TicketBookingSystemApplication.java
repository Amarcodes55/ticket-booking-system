package com.ticketbooking;

import com.ticketbooking.entity.Theatre;
import com.ticketbooking.repository.TheatreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TicketBookingSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketBookingSystemApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(TheatreRepository theatreRepository) {
        return (args) -> {
            // Insert a Theatre
            Theatre t1 = new Theatre();
            t1.setName("PVR Cinemas");
            t1.setCity("Bangalore");
            t1.setAddress("Koramangala");

            theatreRepository.save(t1);

            System.out.println("Theatre saved successfully!");
        };
    }
}
