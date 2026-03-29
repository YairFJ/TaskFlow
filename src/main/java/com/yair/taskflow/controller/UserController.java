package com.yair.taskflow.controller;

import com.yair.taskflow.DTOs.CreateUserRequest;
import com.yair.taskflow.DTOs.UpdateUserRequest;
import com.yair.taskflow.DTOs.UserDTO;
import com.yair.taskflow.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/users")
@RestController
public class UserController {
    private final UserService service;

    UserController(UserService service){
        this.service = service;
    }

    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable Long id){
        return service.getUser(id);
    }

    @GetMapping
    public List<UserDTO> getUsers(){
        return getUsers();
    }

    @PostMapping
    void createUser(CreateUserRequest request){
        service.createUser(request);
    }

    @PutMapping("/{id}")
    UserDTO updateUser(@PathVariable Long id, @RequestBody UpdateUserRequest dto){
        return service.updateUser(id, dto);
    }

    @DeleteMapping("/{id}")
    void deleteUser(@PathVariable Long id){
        service.deleteUser(id);
    }

}
