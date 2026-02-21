package com.devboard.devboard_backend.security;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
    private String email;
}