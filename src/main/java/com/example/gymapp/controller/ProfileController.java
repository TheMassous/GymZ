package com.example.gymapp.controller;

import com.example.gymapp.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final AuthService userService;

    public ProfileController(AuthService userService) {
        this.userService = userService;
    }

    @PutMapping("/update/fullname")
    public ResponseEntity<?> updateFullName(@RequestParam String email, @RequestParam String fullName) {
        userService.updateFullName(email, fullName);
        return ResponseEntity.ok("Full name updated");
    }

    @PutMapping("/update/password")
    public ResponseEntity<?> updatePassword(@RequestParam String email, @RequestParam String password) {
        userService.updatePassword(email, password);
        return ResponseEntity.ok("Password updated");
    }

        @PutMapping("/update/image")
        public ResponseEntity<?> updateImage(@RequestParam String email, @RequestPart MultipartFile imageFile) {
            userService.updateImage(email, imageFile);
            return ResponseEntity.ok("Image updated");
        }
}
