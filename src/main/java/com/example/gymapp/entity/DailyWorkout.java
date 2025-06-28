package com.example.gymapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class DailyWorkout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private int day; // E.g., "Day 1", "Day 2", etc.

    @Setter
    @ManyToOne
    private User user;

    @Getter
    @Setter
    @ManyToMany
    private List<Workout> workouts = new ArrayList<>();



}
