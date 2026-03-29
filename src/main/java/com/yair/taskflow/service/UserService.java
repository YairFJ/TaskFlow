package com.yair.taskflow.service;

import com.yair.taskflow.DTOs.CreateUserRequest;
import com.yair.taskflow.DTOs.UpdatePasswordRequest;
import com.yair.taskflow.DTOs.UpdateUserRequest;
import com.yair.taskflow.DTOs.UserDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    UserDTO getUser(Long id);
    List<UserDTO> getUsers();
    UserDTO createUser(CreateUserRequest request);
    void deleteUser(Long id);
    UserDTO updateUser(Long id, UpdateUserRequest request);
    void updatePassword(Long id,UpdatePasswordRequest request);
}
