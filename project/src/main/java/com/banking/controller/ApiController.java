package com.banking.controller;

import com.banking.entity.Admin;
import com.banking.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private AuthService authService;

    // API Info
    @GetMapping("")
    public ResponseEntity<Map<String, String>> apiInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("application", "Banking Management System API");
        info.put("version", "1.0.0");
        info.put("description", "REST API for Banking Operations");
        info.put("endpoints", "/api/auth/login, /api/accounts, /api/reports");
        return ResponseEntity.ok(info);
    }

    // Admin Login
    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        Optional<Admin> adminOpt = authService.authenticate(username, password);

        Map<String, Object> response = new HashMap<>();
        if (adminOpt.isPresent()) {
            Admin admin = adminOpt.get();
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("admin", Map.of(
                    "id", admin.getId(),
                    "username", admin.getUsername(),
                    "role", admin.getRole()
            ));
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Invalid credentials");
            return ResponseEntity.badRequest().body(response);
        }
    }
}

