package com.example.gymapp.repository;

import com.example.gymapp.entity.TrainerBooking;
import com.example.gymapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface TrainerBookingRepository extends JpaRepository<TrainerBooking, Long> {
    List<TrainerBooking> findByMember(User member);
    List<TrainerBooking> findByTrainer(User trainer);
    List<TrainerBooking> findByTrainerEmailAndAccepted(String trainerEmail, boolean accepted);
}