package com.example.gymapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "activities")
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @Column(name = "user_name")
    private String userName;

    @Getter
    @Setter
    @Column(name = "action")
    private String action;

    @Getter
    @Setter
    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    @Getter
    @Setter
    @Column(name = "details")
    private String details;



    // Constructors, getters, setters
}
