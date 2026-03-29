package com.yair.taskflow.DTOs;

import com.yair.taskflow.domain.TaskState;
import lombok.Getter;

@Getter
public class TaskResponse {
    private final Long id;
    private final String name;
    private final String description;
    private final TaskState state;

    public TaskResponse(Long id, String name, String description, TaskState state) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.state = state;
    }
}
