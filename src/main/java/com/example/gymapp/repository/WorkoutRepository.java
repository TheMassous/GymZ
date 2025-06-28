package com.example.gymapp.repository;

import com.example.gymapp.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByTargetedMuscle(Workout.MuscleGroup targetedMuscle);
}