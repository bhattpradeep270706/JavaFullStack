package com.habitup.backend.controller;

import com.habitup.backend.model.User;
import com.habitup.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService service;

    // ✅ REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User savedUser = service.register(user);
        return ResponseEntity.ok(savedUser);
    }

    // ✅ LOGIN (FIXED PROPERLY)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> data) {

        String email = data.get("email");
        String password = data.get("password");

        Optional<User> userOpt = service.login(email, password);

        if (userOpt.isPresent()) {
            return ResponseEntity.ok(userOpt.get());
        }

        return ResponseEntity.status(401)
                .body(Map.of("error", "Invalid Credentials"));
    }
}