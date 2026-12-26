package com.example.gymapp.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;

    private String role;

    @Getter
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // never sent back by the API
    private String password;
    private String faceImagePath;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<DailyWorkout> dailyWorkouts = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(mappedBy = "enrolledUsers")
    private List<ClassSession> classSessions = new ArrayList<>();


    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<TrainerBooking> bookedTrainerSessions = new ArrayList<>();

    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<TrainerBooking> trainerBookings = new ArrayList<>();

    public void addTrainerBookingAsMember(TrainerBooking booking) {
        bookedTrainerSessions.add(booking);
        booking.setMember(this);
    }
    public void addTrainerBookingAsTrainer(TrainerBooking booking) {
        trainerBookings.add(booking);
        booking.setTrainer(this);
    }

    public User orElseThrow() {
        return Optional.ofNullable(this)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}