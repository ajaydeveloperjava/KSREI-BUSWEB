package com.ksr.busapp.service;


import com.ksr.busapp.model.User;
import com.ksr.busapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // SIGNUP
    public String signup(User user) {

        if (repo.existsByEmail(user.getEmail())) {
            return "Email already registered!";
        }

        // Save password directly (plain text)
        repo.save(user);

        return "Signup successful!";
    }

    // LOGIN
    public String login(String email, String password) {

        User user = repo.findByEmail(email);

        if (user == null) {
            return "Email not found!";
        }

        if (!password.equals(user.getPassword())) {
            return "Wrong password!";
        }

        return "Login successful!";
    }
}
