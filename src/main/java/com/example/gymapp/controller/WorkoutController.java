package com.example.gymapp.controller;

import com.example.gymapp.entity.Workout;
import com.example.gymapp.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    private final WorkoutService workoutService;

    @Autowired
    public WorkoutController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @GetMapping("/all")
    public List<Workout> getAllWorkouts() {
        return workoutService.getAll();
    }


    @GetMapping("/muscle/{muscle}")
    public List<Workout> getWorkouts(@PathVariable String muscle) {
        if (muscle != null) {
            return workoutService.getByMuscle(muscle);
        }
        return workoutService.getAll();
    }

    @PostMapping("/create")
    @ResponseBody
    public Workout createWorkout(@RequestBody Workout workout) {
        return workoutService.create(workout);
    }
    @GetMapping("/test")
    public String test() {
        return "Workout test works!";
    }

}
