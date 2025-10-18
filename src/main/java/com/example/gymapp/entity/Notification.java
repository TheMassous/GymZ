package com.example.gymapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter @Setter
    private Long id;

    @Getter @Setter
    private String title;       // e.g., "Your class starts in 1 hour"

    @Getter @Setter
    private String description; // optional extra details

    @Getter @Setter
    private LocalDateTime time;

    @Getter @Setter
    private boolean is_read = false;

    @ManyToOne
    @Getter @Setter
    private User user;          // link notification to a specific user

    // getters and setters
}

