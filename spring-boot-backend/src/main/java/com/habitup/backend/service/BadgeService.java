package com.habitup.backend.service;

import com.habitup.backend.model.Badge;
import com.habitup.backend.repository.BadgeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BadgeService {

    @Autowired
    private BadgeRepository repo;

    // GET BADGES BY USER
    public List<Badge> getBadgesByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    // AWARD BADGE (PREVENT DUPLICATES)
    public Optional<Badge> awardBadge(Long userId, Badge badge) {

        Optional<Badge> existing = repo.findByUserIdAndNameAndLevel(
                userId,
                badge.getName(),
                badge.getLevel()
        );

        if (existing.isPresent()) {
            return Optional.empty();
        }

        badge.setUserId(userId);
        return Optional.of(repo.save(badge));
    }
}