package com.example.gymapp.service;

import com.example.gymapp.entity.ClassSession;
import com.example.gymapp.entity.User;
import com.example.gymapp.repository.ClassSessionRepository;
import com.example.gymapp.repository.UserRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class ClassSessionService {

    private final ClassSessionRepository classRepo;
    private final UserRepo userRepo;
    private final String uploadDir = "uploads/faces/";
    private final NotificationService notificationService;

    public ClassSessionService(ClassSessionRepository classRepo, UserRepo userRepo, NotificationService notificationService) {
        this.classRepo = classRepo;
        this.userRepo = userRepo;
        this.notificationService = notificationService;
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

        String title = "Class booked: " + session.getTitle() ;
        String description = "Your class is scheduled at " + session.getStartTime();

        notificationService.createNotification(email, title, description);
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
        classRepo.delete(session);
    }


    public void unenrollUser(Long classId, String email) {
        User user = userRepo.findByEmail(email);
        ClassSession session = classRepo.findById(classId).orElseThrow();
        session.getEnrolledUsers().remove(user);
        classRepo.save(session);
        
    }
    public List<String> getClassPhotos(Long classId) {
        ClassSession session = classRepo.findById(classId).orElseThrow();
        return session.getPhotos();
    }

    public String addClassPhoto(Long classId, MultipartFile file) {
        try {
            ClassSession session = classRepo.findById(classId).orElseThrow();

            // Generate unique filename
            String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(uploadDir + filename);
            Files.createDirectories(filePath.getParent());

            // Save file
            Files.copy(file.getInputStream(), filePath);

            // Save photo URL to class session
            String photoUrl = "/images/" + filename;
            session.getPhotos().add(photoUrl);
            classRepo.save(session);

            return photoUrl;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file", e);
        }
    }

    public void deleteClassPhoto(Long classId, String photoUrl) {
        ClassSession session = classRepo.findById(classId).orElseThrow();
        
        // Decode the URL and extract just the filename
        String filename;
        if (photoUrl.contains("/")) {
            filename = photoUrl.substring(photoUrl.lastIndexOf('/') + 1);
        } else {
            filename = photoUrl;
        }

        // Find and remove the photo URL that contains this filename
        boolean removed = session.getPhotos().removeIf(photo -> photo.contains(filename));
        if (!removed) {
            throw new RuntimeException("Photo URL not found in session: " + filename);
        }

        // Delete file from filesystem
        try {
            Files.deleteIfExists(Paths.get(uploadDir + filename));
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file", e);
        }

        classRepo.save(session);
    }

}