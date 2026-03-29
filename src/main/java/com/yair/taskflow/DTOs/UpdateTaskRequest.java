package com.yair.taskflow.DTOs;

import com.yair.taskflow.domain.TaskState;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class UpdateTaskRequest {
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;
    @Size(max = 500, message = "Name cannot exceed 500 characters")
    private String description;
    private TaskState state;

    UpdateTaskRequest(String name, String description, TaskState state){
        this.name = name;
        this.description= description;
        this.state = state;

    }
}
