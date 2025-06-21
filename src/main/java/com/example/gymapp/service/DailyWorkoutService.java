package com.example.gymapp.service;

import com.example.gymapp.entity.DailyWorkout;
import com.example.gymapp.entity.User;
import com.example.gymapp.entity.Workout;
import com.example.gymapp.repository.DailyWorkoutRepository;
import com.example.gymapp.repository.UserRepo;
import com.example.gymapp.repository.WorkoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DailyWorkoutService {
    private final DailyWorkoutRepository dailyWorkoutRepository;
    private final WorkoutRepository workoutRepository;
    private final UserRepo userRepo;


    public DailyWorkoutService(DailyWorkoutRepository dailyWorkoutRepository, WorkoutRepository workoutRepository, UserRepo userRepo) {
        this.dailyWorkoutRepository = dailyWorkoutRepository;
        this.workoutRepository = workoutRepository;
        this.userRepo = userRepo;
    }

    public DailyWorkout saveDailyWorkout(String email, int day, List<Long> workoutIds) {
        User user = userRepo.findByEmail(email).orElseThrow();
        List<Workout> workouts = workoutRepository.findAllById(workoutIds);

        DailyWorkout dw = dailyWorkoutRepository.findByUserAndDay(user, day);
        if (dw == null) dw = new DailyWorkout();

        dw.setUser(user);
        dw.setDay(day);
        dw.setWorkouts(workouts);
        return dailyWorkoutRepository.save(dw);
    }

    public List<Workout> getWorkoutsForDay(String email, int dayOfWeek) {
        User user = userRepo.findByEmail(email).orElseThrow();
        DailyWorkout dailyWorkout = dailyWorkoutRepository.findByUserAndDay(user, dayOfWeek);
        return dailyWorkout != null ? dailyWorkout.getWorkouts() : new ArrayList<>();
    }

    public void addWorkoutToDay(int dayOfWeek, Long workoutId) {
        Workout workout = workoutRepository.findById(workoutId).orElseThrow(() -> new RuntimeException("Workout not found"));
        DailyWorkout dailyWorkout = dailyWorkoutRepository.findByDay(dayOfWeek).stream().findFirst().orElse(new DailyWorkout());
        dailyWorkout.getWorkouts().add(workout);
        dailyWorkoutRepository.save(dailyWorkout);
    }

}
