package com.yair.taskflow.entity;

import com.yair.taskflow.exception.EmailException;
import com.yair.taskflow.exception.NameException;
import com.yair.taskflow.exception.PasswordException;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
public class User {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    @Column(name = "username", nullable = false)
    private String username;
    @Email(message = "The email's format is invalid")
    @Column(name = "email", unique = true, nullable = false)
    private String email;
    @Column(name = "password", nullable = false)
    @Setter
    private String password;
    @OneToMany(mappedBy = "user")
    private List<Task> tasks;
    @Getter @Setter
    private boolean available;


    public User(String username, String email, String password){
        if(username == null || username.isEmpty()){
            throw new NameException("User must have a name");
        }
        this.username = username;

        if(email == null || email.isEmpty()){
            throw new EmailException("User must have an email");
        }
        this.email = email;

        if(password == null || password.isEmpty()){
            throw new PasswordException("User must have a password");
        }
        this.password = password;
        this.available = true;
    }

    public void update(String email, String username){
        this.email = email;
        this.username = username;
    }

}
