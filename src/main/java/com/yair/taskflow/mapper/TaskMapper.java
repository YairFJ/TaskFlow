package com.yair.taskflow.mapper;

import com.yair.taskflow.DTOs.TaskResponse;
import com.yair.taskflow.entity.Task;

public class TaskMapper {
    public static TaskResponse toResponse(Task task){
        return new TaskResponse(
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getState()
        );
    }
}
