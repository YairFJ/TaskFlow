package com.yair.taskflow.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class RegisterRequest {
    @Email(message = "The email's format is invalid")
    @NotBlank(message = "Email cannot be empty")
    private final String email;
    @NotBlank(message = "Username cannot be empty")
    private final String username;
    @NotBlank(message = "Password cannot be empty")
    @NotNull
    private final String password;

    RegisterRequest(String email, String username, String password){
        this.email = email;
        this.username = username;
        this.password = password;
    }


}
