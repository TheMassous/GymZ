package com.example.gymapp.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user")
public class User{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;

    private String role;

    @Getter
    private String password;
    private String faceImagePath;


    @OneToMany(mappedBy = "user")
    private List<DailyWorkout> dailyWorkouts = new ArrayList<>();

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
}
