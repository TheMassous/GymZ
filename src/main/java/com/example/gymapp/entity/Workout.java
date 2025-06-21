package com.example.gymapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table

public class Workout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;           // e.g., "Push-ups"
    private String description;    // optional
    private String category;// e.g., "Strength", "Cardio"
    @Enumerated(EnumType.STRING)
    private MuscleGroup targetedMuscle; // e.g., "Chest", "Legs", "Back"

    public enum MuscleGroup {
        CHEST, BACK, LEGS, SHOULDERS, ARMS, CORE
    }

}

