package com.example.SecurityDemo.controller;


import com.example.SecurityDemo.model.User;
import com.example.SecurityDemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.registerUser(user);
    }

    @GetMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password){
        User user = userService.findByUsername(username);
        if(user != null && user.getPassword().equals(password)){
            return "Login Successful!";
        }
        return "Invalid Credentiails";
    }
}
