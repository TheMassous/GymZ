package com.example.gymapp.controller;

import com.example.gymapp.entity.TrainerBooking;
import com.example.gymapp.entity.User;
import com.example.gymapp.repository.UserRepo;
import com.example.gymapp.service.TrainerBookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/trainer-bookings")
public class TrainerBookingController {

    private final TrainerBookingService service;
    private final UserRepo userRepo;

    public TrainerBookingController(TrainerBookingService service, UserRepo userRepo) {
        this.service = service;
        this.userRepo = userRepo;
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookTrainer(
            @RequestParam String memberEmail,
            @RequestParam String trainerEmail,
            @RequestParam(required = false) String notes
    ) {
        return ResponseEntity.ok(service.bookTrainer(memberEmail, trainerEmail, notes));
    }

    @DeleteMapping("/unbook")
    public ResponseEntity<?> unbookTrainer(
            @RequestParam String memberEmail,
            @RequestParam String trainerEmail
    ) {
        return ResponseEntity.ok(service.unbookTrainer(memberEmail, trainerEmail));
    }


//    @GetMapping("/member")
//    public List<TrainerBooking> getMemberBookings(@RequestParam String email) {
//        return service.getMemberBookings(email);
//    }

    @GetMapping("/trainer")
    public List<TrainerBooking> getTrainerBookings(@RequestParam String email) {
        return service.getTrainerBookings(email);
    }

    @PutMapping("/accept")
    public ResponseEntity<?> acceptBooking(@RequestParam Long bookingId) {
        service.acceptBooking(bookingId);
        return ResponseEntity.ok("Booking accepted");
    }

    @GetMapping("/trainer/pending")
    public List<TrainerBooking> getPendingClients(@RequestParam String email) {
        return service.getTrainerBookingsByAccepted(email, false);
    }

    @GetMapping("/trainer/accepted")
    public List<TrainerBooking> getAcceptedClients(@RequestParam String email) {
        return service.getTrainerBookingsByAccepted(email, true);
    }

    @GetMapping("/available-trainers")
    public List<User> getAvailableTrainers() {
        return userRepo.findByRole("trainer");
    }

    @GetMapping("/member/booked")
    public List<TrainerBooking> getBookedTrainers(@RequestParam String email) {
        return service.getMemberBookings(email);
    }
}

