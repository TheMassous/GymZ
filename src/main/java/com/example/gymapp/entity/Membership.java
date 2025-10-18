package com.example.gymapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@Entity
@Table(name = "memberships")
public class Membership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private MembershipType type;

    private LocalDateTime startDate;
    private LocalDateTime endDate;


    private boolean isActive = true;

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(endDate);
    }

    public boolean isValid() {
        return isActive && !isExpired();
    }


    // Constructors, getters, setters
}