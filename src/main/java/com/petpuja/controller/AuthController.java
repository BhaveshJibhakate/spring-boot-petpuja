package com.petpuja.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.petpuja.dto.LoginRequest;
import com.petpuja.dto.LoginResponse;
import com.petpuja.entity.Users;
import com.petpuja.service.AuthService;

@RestController
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/auth/register")
    public String registerUser(@RequestBody Users user) {

        return authService.registerUser(user);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<LoginResponse> loginUser(
            @RequestBody LoginRequest loginRequest) {

        return authService.loginUser(loginRequest);
    }
}