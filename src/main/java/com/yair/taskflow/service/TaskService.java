package com.yair.taskflow.service;

import com.yair.taskflow.DTOs.CreateTaskRequest;
import com.yair.taskflow.DTOs.TaskResponse;
import com.yair.taskflow.DTOs.UpdateTaskRequest;
import com.yair.taskflow.entity.User;

import java.util.List;


public interface TaskService {
    TaskResponse createTask(CreateTaskRequest request, User user);
    TaskResponse editTask(Long id, UpdateTaskRequest newTask);
    TaskResponse getTask(Long id);
    List<TaskResponse> getTasks();
    void completeTask(Long id);
    void reopenTask(Long id);
    void cancelTask(Long id);


}
