package com.yair.taskflow.service;

import com.yair.taskflow.DTOs.CreateUserRequest;
import com.yair.taskflow.DTOs.UpdatePasswordRequest;
import com.yair.taskflow.DTOs.UpdateUserRequest;
import com.yair.taskflow.DTOs.UserDTO;
import com.yair.taskflow.config.SecurityConfig;
import com.yair.taskflow.exception.AvailabilityException;
import com.yair.taskflow.exception.PasswordException;
import com.yair.taskflow.exception.UserNotFoundException;
import com.yair.taskflow.mapper.UserMapper;
import com.yair.taskflow.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.yair.taskflow.entity.User;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository repository;

    UserServiceImpl(UserRepository repository){
        this.repository = repository;
    }

    @Override
    public UserDTO getUser(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return UserMapper.toUserDTO(user);
    }


    @Override
    public List<UserDTO> getUsers() {
        List<User> userList = repository.findAll().stream().toList();

        return userList.stream().
                map(
                        UserMapper::toUserDTO
                ).toList();

    }

    @Override
    public UserDTO createUser(CreateUserRequest request) {
        String password = SecurityConfig.passwordEncoder().encode(request.getPassword());
        User user = new User(
                request.getUsername(),
                request.getEmail(),
                password
                );
        User savedUser = repository.save(user);
        return UserMapper.toUserDTO(
                savedUser
        );
    }

    @Override
    public void deleteUser(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("The user doesn't exist"));

        if(!user.isAvailable()){
            throw new AvailabilityException("The user has already been disabled");
        }

        user.setAvailable(false);

    }

    @Override
    public UserDTO updateUser(Long id, UpdateUserRequest request) {
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.update(request.getEmail(), request.getUsername());

        return UserMapper.toUserDTO(
                user
        );
    }

    @Override
    public void updatePassword(Long id,UpdatePasswordRequest dto) {
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if(!SecurityConfig.passwordEncoder().matches(dto.getCurrentPassword(), user.getPassword())){
            throw new PasswordException("The current password is incorrect");
        }
        user.setPassword(dto.getNewPassword());
        repository.save(user);
    }
}
