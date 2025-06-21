package com.example.gymapp.controller;
import com.example.gymapp.dto.LoginRequest;
import com.example.gymapp.dto.UserRegistrationRequest;
import com.example.gymapp.entity.User;
import com.example.gymapp.repository.UserRepo;
import com.example.gymapp.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepo userRepo;

    public AuthController(AuthService authService, UserRepo userRepo) {
        this.authService = authService;
        this.userRepo = userRepo;
    }

    @GetMapping("/members")
    public List<User> getMembers() {
        return authService.getAllMembers();
    }

    @GetMapping("/admins")
    public List<User> getAdmins() {
        return authService.getAllAdmins();
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest) {
        boolean authenticated = authService.authenticate(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        return authenticated ? "Login successful" : "Invalid credentials";
    }
    @PostMapping("users")
    public User addUser(@RequestBody User user) {
        return authService.addUser(user);
    }
    @GetMapping("/test")
    public String test() {
        return "Hello!";
    }

    @PostMapping(value="/register",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> register(
            @RequestPart("user") UserRegistrationRequest request,
            @RequestPart("faceImage") MultipartFile imageFile
    ) {
        authService.registerUser(request, imageFile);
        return ResponseEntity.ok("User registered successfully");
    }
    @GetMapping("/me")
    public Optional<User> getUser(@RequestParam String email) {
        return userRepo.findByEmail(email);
    }
}
