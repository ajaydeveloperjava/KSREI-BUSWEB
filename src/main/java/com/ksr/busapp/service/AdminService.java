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

    // Signup method
    public Admin signup(String name, String phoneNumber, String email, String password) throws Exception {
        if (repo.findByPhoneNumber(phoneNumber) != null || repo.findByEmail(email) != null) {
            throw new Exception("Already registered!");
        }
        Admin admin = new Admin(name, phoneNumber, email, password);
        return repo.save(admin);
    }

    // Login method
    public Admin login(String phoneNumber, String password) throws Exception {
        Admin admin = repo.findByPhoneNumber(phoneNumber);
        if (admin == null) {
            throw new Exception("User not registered!");
        }
        if (!admin.getPassword().equals(password)) {
            throw new Exception("Incorrect password!");
        }
        return admin; // Login success
    }
}
