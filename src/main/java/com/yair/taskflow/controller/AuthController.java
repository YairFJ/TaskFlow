package com.yair.taskflow.controller;

import com.yair.taskflow.DTOs.LoginRequest;
import com.yair.taskflow.DTOs.LoginResponse;
import com.yair.taskflow.DTOs.RegisterRequest;
import com.yair.taskflow.DTOs.RegisterResponse;
import com.yair.taskflow.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/auth")
@RestController
public class AuthController {
    private final AuthService authService;

    AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request){
        return authService.register(request);
    }

    @GetMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }


}
