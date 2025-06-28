package com.example.gymapp.controller;

import com.example.gymapp.entity.ClassSession;
import com.example.gymapp.service.ClassSessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
public class ClassSessionController {

    private final ClassSessionService service;

    public ClassSessionController(ClassSessionService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<ClassSession> create(@RequestBody ClassSession request) {
        return ResponseEntity.ok(service.create(request));
    }


    @GetMapping("/all")
    public List<ClassSession> getAll() {
        return service.getAll();
    }

    @PostMapping("/enroll")
    public ResponseEntity<?> enroll(@RequestParam Long classId, @RequestParam String email) {
        service.enrollUser(classId, email);
        return ResponseEntity.ok("Enrolled");
    }

    @GetMapping("/user")
    public List<ClassSession> getUserClasses(@RequestParam String email) {
        return service.getUserClasses(email);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassSession> update(@PathVariable Long id, @RequestBody ClassSession request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Class deleted");
    }

    @DeleteMapping("/unenroll")
    public ResponseEntity<String> unenroll(@RequestParam Long classId, @RequestParam String email) {
        service.unenrollUser(classId, email);
        return ResponseEntity.ok("Unenrolled");
    }



}
