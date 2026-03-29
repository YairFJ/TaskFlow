package com.yair.taskflow.service;

import com.yair.taskflow.DTOs.LoginRequest;
import com.yair.taskflow.DTOs.LoginResponse;
import com.yair.taskflow.DTOs.RegisterRequest;
import com.yair.taskflow.DTOs.RegisterResponse;
import com.yair.taskflow.config.SecurityConfig;
import com.yair.taskflow.entity.User;
import com.yair.taskflow.exception.EmailException;
import com.yair.taskflow.exception.PasswordException;
import com.yair.taskflow.exception.UserNotFoundException;
import com.yair.taskflow.mapper.UserMapper;
import com.yair.taskflow.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository repository;

    public AuthServiceImpl(UserRepository repository){
        this.repository = repository;
    }

    @Override
    public RegisterResponse register(RegisterRequest request) {
            if(repository.findByEmail(request.getEmail()).isPresent()){
                throw new EmailException("Email already exists");
            }

            String encodePassword = SecurityConfig.passwordEncoder().encode(request.getPassword());

            User user = new User(request.getEmail(),
                    request.getUsername(),
                    encodePassword);

            repository.save(user);

            return UserMapper.toRegisterResponse(user);

    }

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if(!SecurityConfig.passwordEncoder().matches(request.getPassword(), user.getPassword())){
            throw  new PasswordException("Password incorrect");
        }

        return new LoginResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername()
        );
    }
}


