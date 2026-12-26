package com.example.gymapp.controller;

import com.example.gymapp.entity.Workout;
import com.example.gymapp.service.DailyWorkoutService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/dailyworkouts")
public class DailyWorkoutController {
    private final DailyWorkoutService dailyWorkoutService;

    @Autowired  // Add this annotation
    public DailyWorkoutController(DailyWorkoutService dailyWorkoutService) {
        this.dailyWorkoutService = dailyWorkoutService;
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveWorkout(
            @RequestParam String email,
            @RequestParam int day,
            @RequestBody Set<Long> workoutIds
    ) {
        return ResponseEntity.ok(dailyWorkoutService.saveDailyWorkout(email, day, workoutIds));
    }



    @GetMapping("/get")
    public List<Workout> getWorkoutsForDay(@RequestParam String email , @RequestParam int dayOfWeek) {
        return dailyWorkoutService.getWorkoutsForDay(email, dayOfWeek);
    }

    @PostMapping("/add")
    public void addWorkoutToDay(@RequestParam String email, @RequestParam int dayOfWeek, @RequestBody Long workoutId) {
        dailyWorkoutService.addWorkoutToDay(email, dayOfWeek, workoutId);
    }


}
