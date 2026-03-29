package com.yair.taskflow.DTOs;

import lombok.Getter;

@Getter
public class RegisterResponse {
    private final Long id;
    private final String email;
    private final String username;

    public RegisterResponse(Long id , String email, String username){
        this.id = id;
        this.email = email;
        this.username = username;
    }
}
