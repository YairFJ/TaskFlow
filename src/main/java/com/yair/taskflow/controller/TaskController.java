package com.yair.taskflow.controller;

import com.yair.taskflow.DTOs.CreateTaskRequest;
import com.yair.taskflow.DTOs.TaskResponse;
import com.yair.taskflow.DTOs.UpdateTaskRequest;
import com.yair.taskflow.entity.User;
import com.yair.taskflow.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/tasks")
@RestController
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public TaskResponse createTask(@Valid @RequestBody CreateTaskRequest request, @RequestBody User user){
        return taskService.createTask(request, user);
    }

    @GetMapping("/{id}")
    public TaskResponse getTask(@PathVariable Long id){
        return taskService.getTask(id);
    }

    @GetMapping
    public List<TaskResponse> getAllTasks(){
        return taskService.getTasks();
    }

    @PutMapping("/{id}")
    public TaskResponse editTask(@PathVariable Long id,@Valid @RequestBody UpdateTaskRequest request){
        return  taskService.editTask(id, request);
    }

    @PatchMapping("/{id}/complete")
    public void completeTask(@PathVariable Long id){
        taskService.completeTask(id);
    }

    @PatchMapping("/{id}/reopen")
    public void reopenTask(@PathVariable Long id){
        taskService.reopenTask(id);
    }

    @PatchMapping("/{id}/cancel")
    public void cancelTask(@PathVariable Long id){
        taskService.cancelTask(id);
    }
}
