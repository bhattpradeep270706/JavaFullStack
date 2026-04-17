package com.habitup.backend.repository;

import com.habitup.backend.model.Badge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BadgeRepository extends JpaRepository<Badge, Long> {

    // Get all badges of a user
    List<Badge> findByUserId(Long userId);

    // Prevent duplicate badge
    Optional<Badge> findByUserIdAndNameAndLevel(Long userId, String name, String level);
}