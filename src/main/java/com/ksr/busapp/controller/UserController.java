package com.ksr.busapp.controller;

import com.ksr.busapp.model.User;
import com.ksr.busapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        return service.signup(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User loginData) {
        return service.login(loginData.getEmail(), loginData.getPassword());
    }
}
