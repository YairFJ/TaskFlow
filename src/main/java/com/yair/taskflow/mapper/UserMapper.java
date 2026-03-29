package com.yair.taskflow.mapper;

import com.yair.taskflow.DTOs.LoginResponse;
import com.yair.taskflow.DTOs.RegisterResponse;
import com.yair.taskflow.DTOs.UserDTO;
import com.yair.taskflow.entity.User;

public class UserMapper {
    public static RegisterResponse toRegisterResponse(User user){
        return new RegisterResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername()
        );
    }

    public static LoginResponse toLoginResponse(User user){
        return new LoginResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername()
        );
    }

    public static UserDTO toUserDTO(User user){
        return new UserDTO(
                user.getId(),
                user.getEmail(),
                user.getUsername()
        );
    }



}
