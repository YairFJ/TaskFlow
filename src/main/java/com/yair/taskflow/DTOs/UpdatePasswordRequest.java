package com.yair.taskflow.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class UpdatePasswordRequest {
    @NotBlank(message = "The password cannot be null")
    private String currentPassword;
    @NotBlank(message = "The password cannot be null")
    private String newPassword;

    public UpdatePasswordRequest(String newPassword, String currentPassword){
        this.newPassword = newPassword;
        this.currentPassword = currentPassword;
    }
}
