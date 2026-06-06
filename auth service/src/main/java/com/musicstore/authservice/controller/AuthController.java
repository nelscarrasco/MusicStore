package com.musicstore.authservice.controller;

import com.musicstore.authservice.model.User;
import com.musicstore.authservice.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestBody Map<String, String> request) {
        Map<String, Object> response = authService.login(
                request.get("username"),
                request.get("password"));
        return ResponseEntity.ok(response);
    }

    // POST /api/auth/register
    @PostMapping("/register")
    public ResponseEntity<User> register(
            @RequestBody Map<String, String> request) {
        User user = authService.register(
                request.get("username"),
                request.get("email"),
                request.get("password"),
                request.getOrDefault("role", "ROLE_CLIENT"));
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    // GET /api/auth/validate?token=xxx
    @GetMapping("/validate")
    public ResponseEntity<Map<String, Object>> validate(
            @RequestParam String token) {
        return ResponseEntity.ok(authService.validateToken(token));
    }

    // GET /api/auth/users
    @GetMapping("/users")
    public ResponseEntity<List<User>> findAll() {
        return ResponseEntity.ok(authService.findAllUsers());
    }

    // GET /api/auth/users/{id}
    @GetMapping("/users/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id) {
        return authService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/auth/users/{id}/toggle
    @PutMapping("/users/{id}/toggle")
    public ResponseEntity<Void> toggle(@PathVariable Long id) {
        authService.toggleUser(id);
        return ResponseEntity.noContent().build();
    }
}
