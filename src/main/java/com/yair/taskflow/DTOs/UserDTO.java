package com.yair.taskflow.DTOs;

import lombok.Getter;

@Getter
public class UserDTO {
    private final Long id;
    private final String email;
    private final String username;

    public UserDTO(Long id, String email, String username){
        this.id = id;
        this.email = email;
        this.username = username;
    }

}
