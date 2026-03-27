package com.example.demo1.controller;

import com.example.demo1.entity.User;
import com.example.demo1.service.MyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {
    @Autowired
    private MyService myService;
    @PostMapping("/auth/register")
    public ResponseEntity<User> registerUser(@RequestBody  User user)
    {
    return ResponseEntity.ok(myService.registerUser(user));

    }

    @PostMapping("/auth/login")
    public ResponseEntity<String> loginUser(@RequestBody User user){
        return myService.checkCredentials(user);
    }
}
