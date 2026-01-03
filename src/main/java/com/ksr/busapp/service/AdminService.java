package com.ksr.busapp.service;

import com.ksr.busapp.model.Admin;
import com.ksr.busapp.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final AdminRepository repo;

    public AdminService(AdminRepository repo) {
        this.repo = repo;
    }

    // SIGNUP
    public Admin signup(Admin admin) {
        if (repo.findByPhoneNumber(admin.getPhoneNumber()) != null) {
            throw new RuntimeException("Phone number already registered!");
        }
        if (repo.findByEmail(admin.getEmail()) != null) {
            throw new RuntimeException("Email already registered!");
        }
        return repo.save(admin);
    }

    // LOGIN
    public Admin login(String phoneNumber, String password) {
        Admin admin = repo.findByPhoneNumber(phoneNumber);

        if (admin == null) {
            throw new RuntimeException("Admin not found!");
        }
        if (!admin.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password!");
        }
        return admin;
    }
}
