package com.yair.taskflow.service;

import com.yair.taskflow.DTOs.LoginRequest;
import com.yair.taskflow.DTOs.LoginResponse;
import com.yair.taskflow.DTOs.RegisterRequest;
import com.yair.taskflow.DTOs.RegisterResponse;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
    RegisterResponse register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
