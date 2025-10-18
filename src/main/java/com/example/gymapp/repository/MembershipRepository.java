package com.example.gymapp.repository;

import com.example.gymapp.entity.Membership;
import com.example.gymapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {

    Optional<Membership> findById(Long userId);
    List<Membership> findByIsActiveTrue();
    Membership findByUserEmail(String userEmail);
    @Query("SELECT m FROM Membership m WHERE m.user.email = :userId AND m.isActive = true AND m.endDate > :now")
    Optional<Membership> findValidMembershipByUserId(@Param("userId") String userId, @Param("now") LocalDateTime now);
}