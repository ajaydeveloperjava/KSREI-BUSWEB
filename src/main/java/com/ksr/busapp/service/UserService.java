package com.ksr.busapp.service;

import com.ksr.busapp.model.User;
import com.ksr.busapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public String signup(User user) {
        if (repo.findByEmail(user.getEmail()) != null) {
            return "Email already registered!";
        }
        repo.save(user);
        return "Signup successful!";
    }

    public String login(String email, String password) {
        User user = repo.findByEmail(email);
        if (user == null) return "Email not found!";
        if (!user.getPassword().equals(password)) return "Wrong password!";
        return "Login successful!";
    }
}
