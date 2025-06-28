package com.example.gymapp.repository;

import com.example.gymapp.entity.ClassSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClassSessionRepository extends JpaRepository<ClassSession, Long> {
    List<ClassSession> findByEnrolledUsers_Email(String email);
}