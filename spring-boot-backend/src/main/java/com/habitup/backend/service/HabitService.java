package com.habitup.backend.service;

import com.habitup.backend.model.Habit;
import com.habitup.backend.repository.HabitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HabitService {

    @Autowired
    private HabitRepository repo;

    // GET HABITS BY USER
    public List<Habit> getHabits(Long userId) {
        return repo.findByUserId(userId);
    }

    // CREATE HABIT
    public Habit create(Long userId, Habit habit) {
        habit.setUserId(userId);
        habit.setStreak(0);
        habit.setLongestStreak(0);
        habit.setCompletedToday(false);
        return repo.save(habit);
    }

    // UPDATE HABIT
    public Optional<Habit> updateHabit(Long habitId, Habit data) {
        return repo.findById(habitId).map(h -> {
            h.setTitle(data.getTitle());
            h.setCategory(data.getCategory());
            h.setFrequency(data.getFrequency());
            h.setDifficulty(data.getDifficulty());
            h.setReminderTime(data.getReminderTime());
            h.setRemindersEnabled(data.isRemindersEnabled());
            return repo.save(h);
        });
    }

    // DELETE HABIT
    public boolean deleteHabit(Long habitId) {
        if (repo.existsById(habitId)) {
            repo.deleteById(habitId);
            return true;
        }
        return false;
    }

    // COMPLETE HABIT (STREAK LOGIC)
    public Optional<Habit> completeHabit(Long habitId) {
        return repo.findById(habitId).map(h -> {

            String today = LocalDate.now().toString();

            if (!h.getHistory().contains(today)) {
                h.getHistory().add(today);
                h.setCompletedToday(true);

                int newStreak = h.getStreak() + 1;
                h.setStreak(newStreak);

                if (newStreak > h.getLongestStreak()) {
                    h.setLongestStreak(newStreak);
                }
            }

            return repo.save(h);
        });
    }

    // SET REMINDER
    public Optional<Habit> setReminder(Long habitId, String time, boolean enabled) {
        return repo.findById(habitId).map(h -> {
            h.setReminderTime(time);
            h.setRemindersEnabled(enabled);
            return repo.save(h);
        });
    }
}