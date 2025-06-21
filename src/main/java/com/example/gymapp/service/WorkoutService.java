package com.example.gymapp.service;

import com.example.gymapp.entity.Workout;
import com.example.gymapp.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutService {
    private final WorkoutRepository workoutRepository;

    public WorkoutService(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    public List<Workout> getAll() {
        return workoutRepository.findAll();
    }

    public List<Workout> getByMuscle(String muscle) {
        try {
            Workout.MuscleGroup group = Workout.MuscleGroup.valueOf(muscle.toUpperCase());
            return workoutRepository.findByTargetedMuscle(group);
        } catch (IllegalArgumentException e) {
            return List.of(); // or throw a custom exception
        }
    }


    public Workout create(Workout workout) {
        return workoutRepository.save(workout);
    }
}