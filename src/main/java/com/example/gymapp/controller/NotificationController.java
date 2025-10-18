package com.example.gymapp.controller;

import com.example.gymapp.entity.Notification;
import com.example.gymapp.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    @Autowired
    private NotificationService notificationService;

    @GetMapping("/user")
    public List<Notification> getUserNotifications(@RequestParam String email) {
        return notificationService.getUserNotifications(email);
    }

    @PostMapping("/create")
    public Notification createNotification(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String title = payload.get("title");
        String description = payload.get("description");

        return notificationService.createNotification(email, title, description);
    }


    @PostMapping("/mark-read/{id}")
    public void markNotificationAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
    }
}

