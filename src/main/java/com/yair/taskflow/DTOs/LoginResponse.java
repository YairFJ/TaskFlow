package com.yair.taskflow.DTOs;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.extern.java.Log;

@Getter
public class LoginResponse {
    private final Long id;
    private final String email;
    private final String username;

    public LoginResponse(Long id, String email, String username){
        this.id = id;
        this.email = email;
        this.username = username;
    }
}
