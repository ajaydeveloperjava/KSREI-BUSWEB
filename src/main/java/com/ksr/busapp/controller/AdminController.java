package com.ksr.busapp.controller;

import com.ksr.busapp.model.Admin;
import com.ksr.busapp.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    // ADMIN SIGNUP
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Admin admin) {
        try {
            Admin saved = service.signup(admin);
            return ResponseEntity.ok("Admin signup successful!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ADMIN LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Admin loginData) {
        try {
            Admin admin = service.login(
                    loginData.getPhoneNumber(),
                    loginData.getPassword()
            );
            return ResponseEntity.ok("Admin login successful!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
