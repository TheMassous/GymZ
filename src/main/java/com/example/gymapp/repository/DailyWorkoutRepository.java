package com.example.gymapp.repository;

import com.example.gymapp.entity.DailyWorkout;
import com.example.gymapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DailyWorkoutRepository extends JpaRepository<DailyWorkout, Long>{
        List<DailyWorkout> findByDay(int day);
        List<DailyWorkout> findByUser(User user);
        DailyWorkout findByUserAndDay(User user, int day);

}

