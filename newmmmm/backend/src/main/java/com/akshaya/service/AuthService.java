package com.akshaya.service;

import com.akshaya.dto.AuthResponse;
import com.akshaya.dto.LoginRequest;
import com.akshaya.dto.SignupRequest;
import com.akshaya.entity.User;
import com.akshaya.repository.UserRepository;
import com.akshaya.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public AuthResponse signup(SignupRequest signupRequest) {
        // Check if user already exists
        if (userRepository.existsByEmail(signupRequest.getEmail())) {
            throw new RuntimeException("Email is already registered");
        }
        
        if (userRepository.existsByPhone(signupRequest.getPhone())) {
            throw new RuntimeException("Phone number is already registered");
        }
        
        if (userRepository.existsByUserId(signupRequest.getUserId())) {
            throw new RuntimeException("User ID is already taken");
        }
        
        // Create new user
        User user = new User();
        user.setUserId(signupRequest.getUserId());
        user.setFullName(signupRequest.getFullName());
        user.setEmail(signupRequest.getEmail());
        user.setPhone(signupRequest.getPhone());
        user.setAadhaar(signupRequest.getAadhaar());
        user.setPasswordHash(passwordEncoder.encode(signupRequest.getPassword()));
        user.setAddress(signupRequest.getAddress());
        user.setDistrict(signupRequest.getDistrict());
        user.setPincode(signupRequest.getPincode());
        user.setIsActive(true);
        
        User savedUser = userRepository.save(user);
        
        // Generate JWT token
        String token = jwtUtil.generateToken(savedUser.getEmail());
        
        return new AuthResponse(
            token,
            savedUser.getId(),
            savedUser.getUserId(),
            savedUser.getFullName(),
            savedUser.getEmail(),
            savedUser.getPhone()
        );
    }
    
    public AuthResponse login(LoginRequest loginRequest) {
        User user;
        
        // Find user by email or phone
        if ("phone".equals(loginRequest.getLoginMethod())) {
            user = userRepository.findByPhone(loginRequest.getIdentifier())
                .orElseThrow(() -> new RuntimeException("User not found"));
        } else {
            user = userRepository.findByEmail(loginRequest.getIdentifier())
                .orElseThrow(() -> new RuntimeException("User not found"));
        }
        
        // Check password
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid password");
        }
        
        if (!user.getIsActive()) {
            throw new RuntimeException("Account is deactivated");
        }
        
        // Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail());
        
        return new AuthResponse(
            token,
            user.getId(),
            user.getUserId(),
            user.getFullName(),
            user.getEmail(),
            user.getPhone()
        );
    }
}




