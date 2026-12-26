package com.example.gymapp.controller;

import com.example.gymapp.entity.Membership;
import com.example.gymapp.entity.MembershipType;
import com.example.gymapp.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/memberships")
@CrossOrigin(origins = "*")
public class MembershipController {

    @Autowired
    private MembershipService membershipService;

    @PostMapping("/create")
    public ResponseEntity<Membership> createMembership(@RequestParam String userEmail, @RequestParam MembershipType type) {
        Membership membership = membershipService.createMembership(userEmail, type);
        return ResponseEntity.ok(membership);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Membership>> getAllMemberships() {
        return ResponseEntity.ok(membershipService.getAllMemberships());
    }

    @GetMapping("/user")
    public ResponseEntity<Membership> getMembershipByUserId(@RequestParam String userEmail) {
        Membership membership = membershipService.getMembershipByEmail(userEmail);
        return ResponseEntity.ok(membership);
    }

    @GetMapping("/check-access/{userEmail}")
    public ResponseEntity<Map<String, Object>> checkUserAccess(@PathVariable String userEmail) {
        boolean hasAccess = membershipService.checkUserAccess(userEmail);
        Map<String, Object> response = Map.of(
                "email", userEmail,
                "hasAccess", hasAccess,
                "message", hasAccess ? "Access granted" : "Access denied"
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{membershipId}/toggle")
    public ResponseEntity<Membership> toggleStatus(@PathVariable Long membershipId) {
        Membership membership = membershipService.toggleStatus(membershipId);
        return ResponseEntity.ok(membership);
    }

    @DeleteMapping("/{membershipId}")
    public ResponseEntity<Void> deleteMembership(@PathVariable Long membershipId) {
        membershipService.deleteMembership(membershipId);
        return ResponseEntity.noContent().build();
    }
}