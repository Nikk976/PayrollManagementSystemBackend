package com.example.payroll.controller;

import com.example.payroll.dto.AuthRequest;
import com.example.payroll.dto.AuthResponse;
import com.example.payroll.model.User;
import com.example.payroll.repository.UserRepository;
import com.example.payroll.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        Optional<User> u = userRepository.findByUsername(req.getUsername());
        if (u.isEmpty()) throw new RuntimeException("Invalid credentials");
        User user = u.get();
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) throw new RuntimeException("Invalid credentials");
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return AuthResponse.builder().accessToken(token).username(user.getUsername()).role(user.getRole().name()).build();
    }
}
