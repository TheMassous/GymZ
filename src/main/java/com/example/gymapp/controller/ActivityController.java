package com.example.gymapp.controller;

import com.example.gymapp.entity.Activity;
import com.example.gymapp.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "*")
public class ActivityController {
    @Autowired
    private ActivityService activityService;

    @GetMapping("/recent")
    public ResponseEntity<List<Activity>> getRecentActivities() {
        return ResponseEntity.ok(activityService.getRecentActivities());
    }

    @PostMapping("/log")
    public ResponseEntity<String> logActivity(@RequestBody Activity activity) {
        activityService.logActivity(
                activity.getUserName(),
                activity.getAction(),
                activity.getDetails()
        );
        return ResponseEntity.ok("Activity logged");
    }
}