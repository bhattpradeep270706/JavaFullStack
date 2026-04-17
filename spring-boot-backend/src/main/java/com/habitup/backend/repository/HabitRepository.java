package com.habitup.backend.repository;

import com.habitup.backend.model.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HabitRepository extends JpaRepository<Habit, Long> {

    // Get all habits for a user
    List<Habit> findByUserId(Long userId);
}