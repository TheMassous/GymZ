package com.example.gymapp.service;

import com.example.gymapp.entity.TrainerBooking;
import com.example.gymapp.entity.User;
import com.example.gymapp.repository.TrainerBookingRepository;
import com.example.gymapp.repository.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainerBookingService {

    private final TrainerBookingRepository bookingRepo;
    private final UserRepo userRepo;

    public TrainerBookingService(TrainerBookingRepository bookingRepo, UserRepo userRepo) {
        this.bookingRepo = bookingRepo;
        this.userRepo = userRepo;
    }

    @Transactional
    public TrainerBooking bookTrainer(String memberEmail, String trainerEmail, String notes) {
        User member = userRepo.findByEmail(memberEmail);
        User trainer = userRepo.findByEmail(trainerEmail);

        TrainerBooking booking = new TrainerBooking();
        booking.setNotes(notes);

        // Use the helper methods that manage bidirectional relationships
        booking.addTrainerBookingAsMember(member);
        booking.addTrainerBookingAsTrainer(trainer);

        return bookingRepo.save(booking);
    }

    public List<TrainerBooking> getMemberBookings(String email) {
        User member = userRepo.findByEmail(email);
        return bookingRepo.findByMember(member);
    }

    public List<TrainerBooking> getTrainerBookings(String email) {
        User trainer = userRepo.findByEmail(email);
        return bookingRepo.findByTrainer(trainer);
    }
}