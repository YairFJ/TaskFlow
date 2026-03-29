package com.yair.taskflow.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class CreateUserRequest {
    @Email
    @NotBlank(message = "The email cannot be null")
    private final String email;
    @NotBlank(message = "The username cannot be null")
    private final String username;
    @NotBlank(message = "The password cannot be null")
    private final String password;

    public CreateUserRequest(String email, String username, String password){
        this.email = email;
        this.username = username;
        this.password = password;
    }
}
