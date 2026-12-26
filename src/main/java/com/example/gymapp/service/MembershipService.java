package com.example.gymapp.service;

import com.example.gymapp.entity.Membership;
import com.example.gymapp.entity.MembershipType;
import com.example.gymapp.entity.User;
import com.example.gymapp.repository.MembershipRepository;
import com.example.gymapp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MembershipService {

    @Autowired
    private MembershipRepository membershipRepository;

    @Autowired
    private UserRepo userRepository;

    public Membership createMembership(String userEmail, MembershipType type) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();
        LocalDateTime startDate = LocalDateTime.now();
        LocalDateTime endDate = startDate.plusDays(type.getDays());

        Membership membership = new Membership();
        membership.setUser(user);
        membership.setType(type);
        membership.setStartDate(startDate);
        membership.setEndDate(endDate);
        return membershipRepository.save(membership);
    }

    public List<Membership> getAllMemberships() {
        return membershipRepository.findAll();
    }

    public Membership getMembershipByEmail(String userEmail) {
        return membershipRepository.findByUserEmail((userEmail));
    }

    public boolean checkUserAccess(String userEmail) {
        Optional<Membership> membership = membershipRepository.findValidMembershipByUserId(userEmail, LocalDateTime.now());
        return membership.isPresent();
    }

    public Membership toggleStatus(Long membershipId) {
        Membership membership = membershipRepository.findById(membershipId).orElseThrow();
        membership.setActive(!membership.isActive());
        return membershipRepository.save(membership);
    }

    public void deleteMembership(Long membershipId) {
        membershipRepository.deleteById(membershipId);
    }
}