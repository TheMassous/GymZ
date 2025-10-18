package com.example.gymapp.service;

import com.example.gymapp.entity.Notification;
import com.example.gymapp.repository.NotificationRepository;
import com.example.gymapp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    @Autowired
    private NotificationRepository notificationRepository;
    @Autowired
    private UserRepo userRepository;

    public List<Notification> getUserNotifications(String email) {
        return notificationRepository.findByUserEmailOrderByTimeDesc(email);
    }

    public Notification createNotification(String email, String title, String description) {
        Notification notification = new Notification();
        notification.setTitle(title);
        notification.setDescription(description);
        notification.setTime(LocalDateTime.now());
        // assuming you have a method to find User by email
        notification.setUser(userRepository.findByEmail(email));
        return notificationRepository.save(notification);
    }

    public void markAsRead(Long notificationId) {
        Notification n = notificationRepository.findById(notificationId).orElseThrow();
        n.set_read(true);
        notificationRepository.save(n);
    }
}
