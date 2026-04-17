package com.habitup.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "badges")
public class Badge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which user owns this badge
    private Long userId;

    // Badge name (e.g., "Consistency King")
    private String name;

    // Level (e.g., Bronze, Silver, Gold)
    private String level;

    // Optional: description for frontend display
    private String description;

    // Optional: date when badge was awarded
    private String awardedDate;

    // 🔹 Default Constructor
    public Badge() {}

    // 🔹 Parameterized Constructor
    public Badge(Long id, Long userId, String name, String level, String description, String awardedDate) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.level = level;
        this.description = description;
        this.awardedDate = awardedDate;
    }

    // 🔹 Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAwardedDate() {
        return awardedDate;
    }

    public void setAwardedDate(String awardedDate) {
        this.awardedDate = awardedDate;
    }
}