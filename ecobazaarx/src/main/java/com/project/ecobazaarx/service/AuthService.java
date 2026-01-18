package com.project.ecobazaarx.service;

import com.project.ecobazaarx.dto.AuthResponse;
import com.project.ecobazaarx.dto.LoginRequest;
import com.project.ecobazaarx.dto.RegisterRequest;
import com.project.ecobazaarx.model.User;
import com.project.ecobazaarx.repository.UserRepository;
import com.project.ecobazaarx.security.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtTokenUtil jwtTokenUtil;
    
    public AuthResponse register(RegisterRequest request) {
        // Validate request
        if (request == null) {
            throw new RuntimeException("Request cannot be null");
        }
        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            throw new RuntimeException("Email is required");
        }
        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            throw new RuntimeException("Password is required");
        }
        if (request.getFullName() == null || request.getFullName().isEmpty()) {
            throw new RuntimeException("Full name is required");
        }
        if (request.getRole() == null || request.getRole().isEmpty()) {
            throw new RuntimeException("Role is required");
        }
        
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        User user = new User();
        user.setName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // Validate role
        try {
            user.setRole(User.Role.valueOf(request.getRole().toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid role. Must be USER, SELLER, or ADMIN");
        }
        
        user.setCreatedAt(java.time.LocalDateTime.now());
        user.setVerified(false);
        user.setEcoScore(0.0);
        
        user = userRepository.save(user);
        
        String token = jwtTokenUtil.generateToken(user.getEmail(), user.getRole().name());
        
        return new AuthResponse(token, user.getEmail(), user.getRole().name(), user.getId(), user.getName());
    }
    
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        String token = jwtTokenUtil.generateToken(user.getEmail(), user.getRole().name());
        
        return new AuthResponse(token, user.getEmail(), user.getRole().name(), user.getId(), user.getName());
    }
}
