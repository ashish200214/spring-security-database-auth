package com.example.demo1.service;

import com.example.demo1.entity.User;
import com.example.demo1.repository.UserRepository;
import com.example.demo1.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class MyService {
    @Autowired
    private UserRepository repository;
    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private CustomUserDetailsService customUserDetailsService ;
    @Autowired
    private AuthenticationManager authenticationManager;

    public User registerUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        repository.save(user);
        return user;
    }

    public ResponseEntity<String> checkCredentials(User user) {
        try
        {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
            return ResponseEntity.ok("Login Successful");

        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(401).body("Invalid Username or Passsword");
        }
    }
}
