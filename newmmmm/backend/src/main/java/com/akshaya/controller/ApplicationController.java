package com.akshaya.controller;

import com.akshaya.entity.Application;
import com.akshaya.entity.User;
import com.akshaya.repository.ApplicationRepository;
import com.akshaya.repository.UserRepository;
import com.akshaya.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000", "file://"})
public class ApplicationController {
    
    @Autowired
    private ApplicationRepository applicationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @GetMapping("/user")
    public ResponseEntity<List<Application>> getUserApplications(@RequestHeader("Authorization") String token) {
        try {
            String email = jwtUtil.extractEmail(token.substring(7));
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            List<Application> applications = applicationRepository.findByUserOrderByCreatedAtDesc(user);
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch applications: " + e.getMessage());
        }
    }
    
    @GetMapping("/track/{applicationId}")
    public ResponseEntity<Application> trackApplication(@PathVariable String applicationId) {
        return applicationRepository.findByApplicationId(applicationId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}




