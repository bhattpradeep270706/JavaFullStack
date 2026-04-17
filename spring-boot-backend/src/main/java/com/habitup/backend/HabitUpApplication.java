package com.habitup.backend;

import com.habitup.backend.model.Template;
import com.habitup.backend.repository.TemplateRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class HabitUpApplication {

    public static void main(String[] args) {
        SpringApplication.run(HabitUpApplication.class, args);

        System.out.println("\n========================================");
        System.out.println("🚀 Backend is running on PORT: 8080");
        System.out.println("👉 Open: http://localhost:8080");
        System.out.println("========================================\n");
    }

    // ✅ Insert default templates (only once)
    @Bean
    public org.springframework.boot.CommandLineRunner runner(TemplateRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new Template(null, "Deep Work Session", "Work", "Daily", "Hard"),
                        new Template(null, "Morning Exercise", "Health", "Daily", "Medium"),
                        new Template(null, "Reading Habit", "Growth", "Daily", "Easy"),
                        new Template(null, "Meditation", "Mindset", "Daily", "Easy"),
                        new Template(null, "Digital Detox", "Mindset", "Weekly", "Hard")
                ));

                System.out.println("✅ Default templates inserted!");
            } else {
                System.out.println("ℹ️ Templates already exist, skipping insert.");
            }
        };
    }
}