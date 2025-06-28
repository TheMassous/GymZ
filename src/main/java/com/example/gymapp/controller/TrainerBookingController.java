package com.example.gymapp.controller;

import com.example.gymapp.entity.TrainerBooking;
import com.example.gymapp.service.TrainerBookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/trainer-bookings")
public class TrainerBookingController {

    private final TrainerBookingService service;

    public TrainerBookingController(TrainerBookingService service) {
        this.service = service;
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookTrainer(
            @RequestParam String memberEmail,
            @RequestParam String trainerEmail,
            @RequestParam(required = false) String notes
    ) {
        return ResponseEntity.ok(service.bookTrainer(memberEmail, trainerEmail, notes));
    }

    @GetMapping("/member")
    public List<TrainerBooking> getMemberBookings(@RequestParam String email) {
        return service.getMemberBookings(email);
    }

    @GetMapping("/trainer")
    public List<TrainerBooking> getTrainerBookings(@RequestParam String email) {
        return service.getTrainerBookings(email);
    }
}

