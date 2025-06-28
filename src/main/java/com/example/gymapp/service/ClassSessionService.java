package com.example.gymapp.service;

import com.example.gymapp.entity.ClassSession;
import com.example.gymapp.entity.User;
import com.example.gymapp.repository.ClassSessionRepository;
import com.example.gymapp.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassSessionService {

    private final ClassSessionRepository classRepo;
    private final UserRepo userRepo;

    public ClassSessionService(ClassSessionRepository classRepo, UserRepo userRepo) {
        this.classRepo = classRepo;
        this.userRepo = userRepo;
    }

    public ClassSession create(ClassSession request) {
        ClassSession session = new ClassSession();
        session.setTitle(request.getTitle());
        session.setDescription(request.getDescription());
        session.setStartTime(request.getStartTime());
        session.setEndTime(request.getEndTime());
        return classRepo.save(session);
    }


    public List<ClassSession> getAll() {
        return classRepo.findAll();
    }

    public void enrollUser(Long classId, String email) {
        User user = userRepo.findByEmail(email);
        ClassSession session = classRepo.findById(classId).stream().findFirst().orElseThrow();
        session.getEnrolledUsers().add(user);
        classRepo.save(session);
    }


    public List<ClassSession> getUserClasses(String email) {
        return classRepo.findByEnrolledUsers_Email(email);
    }

    public ClassSession update(Long id, ClassSession request) {
        ClassSession session = classRepo.findById(id).orElseThrow();
        session.setTitle(request.getTitle());
        session.setDescription(request.getDescription());
        session.setStartTime(request.getStartTime());
        session.setEndTime(request.getEndTime());
        return classRepo.save(session);
    }

    public void delete(Long id) {
        ClassSession session = classRepo.findById(id).orElseThrow();
    }


    public void unenrollUser(Long classId, String email) {
        User user = userRepo.findByEmail(email);
        ClassSession session = classRepo.findById(classId).orElseThrow();
        session.getEnrolledUsers().remove(user);
        classRepo.save(session);
        
    }
}

