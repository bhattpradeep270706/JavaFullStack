package com.habitup.backend.controller;

import com.habitup.backend.model.Badge;
import com.habitup.backend.service.BadgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/badges")
@CrossOrigin(origins = "*")
public class BadgeController {

    @Autowired
    private BadgeService service;

    // ✅ GET USER BADGES
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Badge>> getBadges(@PathVariable Long userId) {
        List<Badge> badges = service.getBadgesByUser(userId);
        return ResponseEntity.ok(badges);
    }

    // ✅ AWARD BADGE (FIXED)
    @PostMapping("/award/{userId}")
    public ResponseEntity<?> awardBadge(@PathVariable Long userId,
                                        @RequestBody Badge badge) {

        Optional<Badge> result = service.awardBadge(userId, badge);

        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }

        return ResponseEntity.badRequest()
                .body(Map.of("error", "Badge already exists"));
    }
}