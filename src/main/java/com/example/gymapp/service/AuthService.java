package com.example.gymapp.service;


import com.example.gymapp.dto.UserRegistrationRequest;
import com.example.gymapp.entity.User;
import com.example.gymapp.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.management.relation.Role;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {

    private final UserRepo userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepo userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> getAllMembers() {
        return userRepository.findByRole("MEMBER");
    }

    public List<User> getAllAdmins() {
        return userRepository.findByRole("ADMIN");
    }

    public boolean authenticate(String email, String password) {
        return userRepository.findByEmail(email)
                .map(user -> passwordEncoder.matches(password, user.getPassword())).orElse(false);
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public void registerUser(UserRegistrationRequest request, MultipartFile imageFile) {
        // 1. Validate role
        String role = request.getRole().toUpperCase();

        // 2. Hash password (we can add encoder later)
        String hashedPassword = passwordEncoder.encode(request.getPassword()); // TODO: hash later

        // 3. Save image
        String fileName = saveImageToDisk(imageFile);

        // 4. Create and save user
        User user = new User();
        user.setFullName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(hashedPassword);
        user.setRole(role);
        user.setFaceImagePath(fileName); // You'll need to add this field

        userRepository.save(user);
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

}

