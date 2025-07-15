package com.example.gymapp.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class ClassSession {
    @Setter
    @Getter
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    private String title;
    
    @Setter
    @Getter
    private String description;

    @Setter
    @Getter
    private LocalDateTime startTime;
    
    @Setter
    @Getter
    private LocalDateTime endTime;

    @ManyToMany
    @JsonIgnore
    @Getter
    @Setter
    private Set<User> enrolledUsers = new HashSet<>();

    @ElementCollection
    @Getter
    @Setter
    private List<String> photos = new ArrayList<>();
}