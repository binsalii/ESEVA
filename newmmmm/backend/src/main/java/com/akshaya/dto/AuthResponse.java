package com.akshaya.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    
    private String token;
    private String type = "Bearer";
    private Long id;
    private String userId;
    private String fullName;
    private String email;
    private String phone;
    
    public AuthResponse(String token, Long id, String userId, String fullName, String email, String phone) {
        this.token = token;
        this.id = id;
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
    }
}




