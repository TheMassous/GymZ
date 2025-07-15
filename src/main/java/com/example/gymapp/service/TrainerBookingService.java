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
    private final TrainerBookingRepository trainerBookingRepository;

    public TrainerBookingService(TrainerBookingRepository bookingRepo, UserRepo userRepo, TrainerBookingRepository trainerBookingRepository) {
        this.bookingRepo = bookingRepo;
        this.userRepo = userRepo;
        this.trainerBookingRepository = trainerBookingRepository;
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

    public void acceptBooking(Long bookingId) {
        TrainerBooking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setAccepted(true);
        bookingRepo.save(booking);
    }

    public List<TrainerBooking> getTrainerBookingsByAccepted(String trainerEmail, boolean accepted) {
        return bookingRepo.findByTrainerEmailAndAccepted(trainerEmail, accepted);
    }


    public String unbookTrainer(String memberEmail, String trainerEmail) {
        User member = userRepo.findByEmail(memberEmail);
        User trainer = userRepo.findByEmail(trainerEmail);

        if (member == null || trainer == null) {
            throw new RuntimeException("Member or trainer not found");
        }

        List<TrainerBooking> bookings = member.getBookedTrainerSessions();
        TrainerBooking bookingToRemove = bookings.stream()
                .filter(booking -> booking.getTrainer().equals(trainer))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        member.getBookedTrainerSessions().remove(bookingToRemove);
        trainer.getTrainerBookings().remove(bookingToRemove);

        trainerBookingRepository.delete(bookingToRemove);

        return "Booking cancelled successfully";
    }
}