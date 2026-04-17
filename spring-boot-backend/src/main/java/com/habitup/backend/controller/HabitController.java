package com.habitup.backend.controller;

import com.habitup.backend.model.Habit;
import com.habitup.backend.service.HabitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
@CrossOrigin(origins = "*")
public class HabitController {

    @Autowired
    private HabitService service;

    // GET ALL HABITS BY USER
    @GetMapping("/{userId}")
    public List<Habit> getHabits(@PathVariable Long userId) {
        return service.getHabits(userId);
    }

    // CREATE HABIT
    @PostMapping("/{userId}")
    public Habit createHabit(@PathVariable Long userId, @RequestBody Habit habit) {
        return service.create(userId, habit);
    }

    // UPDATE HABIT
    @PutMapping("/{habitId}")
    public ResponseEntity<?> updateHabit(@PathVariable Long habitId, @RequestBody Habit habit) {
        return service.updateHabit(habitId, habit)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE HABIT
    @DeleteMapping("/{habitId}")
    public ResponseEntity<?> deleteHabit(@PathVariable Long habitId) {
        return service.deleteHabit(habitId)
                ? ResponseEntity.ok("Deleted")
                : ResponseEntity.notFound().build();
    }

    // COMPLETE HABIT
    @PostMapping("/complete/{habitId}")
    public ResponseEntity<?> completeHabit(@PathVariable Long habitId) {
        return service.completeHabit(habitId)
                .map(h -> ResponseEntity.ok(h))
                .orElse(ResponseEntity.notFound().build());
    }

    // SET REMINDER
    @PostMapping("/reminder/{habitId}")
    public ResponseEntity<?> setReminder(@PathVariable Long habitId,
                                         @RequestBody java.util.Map<String, Object> body) {

        String time = body.get("time").toString();
        boolean enabled = Boolean.parseBoolean(body.get("enabled").toString());

        return service.setReminder(habitId, time, enabled)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}