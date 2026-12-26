package com.example.gymapp.service;

import com.example.gymapp.entity.User;
import com.example.gymapp.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;

@Service
public class AuthService {

    private final UserRepo userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepo userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> getAllMembers() {
        List<User> users = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if(user.getRole().equals("MEMBER"))
                users.add(user);
        }
        return users;
    }

    public List<User> getAllAdmins() {
        List<User> users = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if(user.getRole().equals("ADMIN"))
                users.add(user);
        }
        return users;
    }

    public List<User> getAllTrainers() {
        List<User> users = new ArrayList<>();
        for (User user : userRepository.findAll()) {
            if(user.getRole().equals("TRAINER"))
                users.add(user);
        }
        return users;
    }



    public boolean authenticate(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user == null) return false;
        return passwordEncoder.matches(password, user.getPassword());

//
//
//                userRepository.findByEmail(email).stream().map(user -> passwordEncoder.matches(password, user.getPassword())).findFirst().orElse(false);
    }

    public User addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public void registerUser(User user, MultipartFile imageFile) {
        // 1. Validate role
        String role = user.getRole() != null ? user.getRole() : "MEMBER";
        // 2. Hash password (we can add encoder later)
        String hashedPassword = passwordEncoder.encode(user.getPassword()); // TODO: hash later

        // 3. Save image
        String fileName = saveImageToDisk(imageFile);


        // 4. Create and save user
        User user2 = new User();
        user2.setFullName(user.getFullName());
        user2.setEmail(user.getEmail());
        user2.setPassword(hashedPassword);
        user2.setRole(role);
        user2.setFaceImagePath(fileName); // You'll need to add this field

        userRepository.save(user2);
    }

    private String saveImageToDisk(MultipartFile file) {
        try {
            String uploadDir = "uploads/faces/";
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            return fileName;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store image", e);
        }
    }

    public void updateFullName(String email, String fullName) {
        User user = userRepository.findByEmail(email);
        if (user == null) throw new RuntimeException("User not found");
        user.setFullName(fullName);
        userRepository.save(user);
    }

    public void updatePassword(String email, String rawPassword) {
        User user = userRepository.findByEmail(email);
        if (user == null) throw new RuntimeException("User not found");
        String hashedPassword = passwordEncoder.encode(rawPassword);
        user.setPassword(hashedPassword);
        userRepository.save(user);
    }

    public void updateImage(String email, MultipartFile imageFile) {
        User user = userRepository.findByEmail(email);
        if (user == null) throw new RuntimeException("User not found");

        // Create a Path object for the upload directory
        Path uploadDir = Paths.get("uploads/faces");
        try {
            // Create directories if they don't exist
            Files.createDirectories(uploadDir);

            // Generate unique filename
            String filename = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();

            // Create complete file path
            Path destinationFile = uploadDir.resolve(filename);

            // Save the file using Files.copy
            Files.copy(
                    imageFile.getInputStream(),
                    destinationFile,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // Update user's image path in database
            user.setFaceImagePath(filename);
            userRepository.save(user);

        } catch (IOException e) {
            throw new RuntimeException("Failed to store image: " + e.getMessage(), e);
        }
    }
}


