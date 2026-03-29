package com.yair.taskflow.service;

import com.yair.taskflow.DTOs.CreateTaskRequest;
import com.yair.taskflow.DTOs.TaskResponse;
import com.yair.taskflow.DTOs.UpdateTaskRequest;
import com.yair.taskflow.entity.Task;
import com.yair.taskflow.entity.User;
import com.yair.taskflow.exception.InvalidTaskStateException;
import com.yair.taskflow.exception.TaskNotFoundException;
import com.yair.taskflow.mapper.TaskMapper;
import com.yair.taskflow.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository repository){
        this.taskRepository = repository;
    }

    @Override
    public TaskResponse createTask(CreateTaskRequest request, User user) {

        Task task = new Task(request.getName(),request.getDescription(), user);
        Task savedTask = taskRepository.save(task);

        return TaskMapper.toResponse(savedTask);
    }

    public TaskResponse getTask(Long id){

        Task task = taskRepository.findById(id)
                .orElseThrow( () -> new TaskNotFoundException("Task not found"));

        return TaskMapper.toResponse(task);
    }

    public List<TaskResponse> getTasks(){
       List<Task> tasks = taskRepository.findAll();

       return tasks.stream()
               .map(
                       TaskMapper::toResponse)
               .toList();
    }

    @Override
    public TaskResponse editTask(Long id, UpdateTaskRequest request){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        if(request.getName() != null){
            task.updateName(request.getName());
        }

        if(request.getDescription() != null){
            task.updateDescription(request.getDescription());
        }

        Task updatedTask = taskRepository.save(task);

        return TaskMapper.toResponse(updatedTask);
    }

    public void completeTask(Long id) throws InvalidTaskStateException{
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        task.complete();
        taskRepository.save(task);
    }

    public void reopenTask(Long id) throws InvalidTaskStateException{
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        task.reopen();
        taskRepository.save(task);
    }

    @Override
    public void cancelTask(Long id) throws InvalidTaskStateException {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        task.cancel();
        taskRepository.save(task);

    }
}
