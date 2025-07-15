package com.example.gymapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Data
public class TrainerBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private User member;

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trainer_id")
    private User trainer;

    @Getter
    @Setter
    private boolean accepted;

    @Getter
    @Setter
    private String notes; // optional: purpose, goals, etc.


    public void addTrainerBookingAsMember(User member) {
        this.member = member;
        member.addTrainerBookingAsMember(this);
    }

    public void addTrainerBookingAsTrainer(User trainer) {
        this.trainer = trainer;
        trainer.addTrainerBookingAsTrainer(this);
    }
}