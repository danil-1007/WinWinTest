package com.example.auth.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.auth.config.JwtUtil;
import com.example.auth.dto.AuthRequest;
import com.example.auth.model.User;
import com.example.auth.repos.UserRepo;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepo userRepo;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepo userRepo, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder ;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
        public ResponseEntity<?> register(@RequestBody AuthRequest req) {

        if (userRepo.findByEmail(req.email).isPresent()) {
            return ResponseEntity.status(409).build();
        }

        User user = new User();
        user.setEmail(req.email);
        user.setPassword_hash(passwordEncoder.encode(req.password));

        userRepo.save(user);
        return ResponseEntity.status(201).build();
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {

        User user = userRepo.findByEmail(req.email)
                .orElseThrow(() -> 
                    new ResponseStatusException(HttpStatus.UNAUTHORIZED)
                );

        if (!passwordEncoder.matches(req.password, user.getPassword_hash())) {
            return ResponseEntity.status(401).build();
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return ResponseEntity.ok(Map.of("token", token));
}
    
}
