package com.ksr.busapp.controller;

import com.ksr.busapp.model.Admin;
import com.ksr.busapp.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    // Signup
    @PostMapping("/signup")
    public ResponseEntity<?> signup(
            @RequestParam String name,
            @RequestParam String phoneNumber,
            @RequestParam String email,
            @RequestParam String password) {

        try {
            Admin admin = service.signup(name, phoneNumber, email, password);
            return ResponseEntity.ok().body(new ApiResponse(true, "Signup successful!", admin));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage(), null));
        }
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestParam String phoneNumber,
            @RequestParam String password) {

        try {
            Admin admin = service.login(phoneNumber, password);
            return ResponseEntity.ok().body(new ApiResponse(true, "Login successful!", admin));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage(), null));
        }
    }

    // JSON response
    public static class ApiResponse {
        private boolean success;
        private String message;
        private Admin admin;

        public ApiResponse(boolean success, String message, Admin admin) {
            this.success = success;
            this.message = message;
            this.admin = admin;
        }

        public boolean isSuccess() { return success; }
        public void setSuccess(boolean success) { this.success = success; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public Admin getAdmin() { return admin; }
        public void setAdmin(Admin admin) { this.admin = admin; }
    }
}
