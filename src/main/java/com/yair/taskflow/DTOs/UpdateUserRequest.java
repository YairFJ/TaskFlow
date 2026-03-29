package com.yair.taskflow.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class UpdateUserRequest {
    @NotBlank(message = "The email cannot be null")
    @Email
    @Size(max = 30,min = 10)
    private final String email;
    @NotBlank(message = "The username cannot be null")
    @Size(min = 7, max = 18)
    private final String username;

    public UpdateUserRequest(String email, String username){
        this.email = email;
        this.username = username;
    }
}
