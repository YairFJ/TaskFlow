package com.yair.taskflow.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class LoginRequest {
    @Email(message = "The email's format is invalid")
    @NotBlank(message = "Email cannot be empty")
    private final String email;
    @NotBlank(message = "Password cannot be empty")
    private final String password;

    public LoginRequest(String email, String password){
        this.email = email;
        this.password = password;
    }
}
