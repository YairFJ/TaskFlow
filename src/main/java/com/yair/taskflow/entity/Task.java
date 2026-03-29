package com.yair.taskflow.entity;

import com.yair.taskflow.domain.TaskState;
import com.yair.taskflow.exception.NameException;
import com.yair.taskflow.exception.InvalidTaskStateException;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Table(name = "Tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name" ,nullable = false)
    private String name;
    @Column(name = "description")
    private String description;
    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false)
    private TaskState state;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Task(String name, String description, User user) throws NameException {
        if(name == null || name.isBlank()){
            throw new NameException("Task must have a name");
        }
        this.name = name;
        this.description = description;
        this.state = TaskState.PENDING;
        this.user = user;
    }
    protected Task(){};

    private boolean isCompleted(){
        return this.state == TaskState.COMPLETED;
    }

    private boolean isCancelled(){
        return  this.state == TaskState.CANCELLED;
    }

    public boolean isPending(){
        return this.state == TaskState.PENDING;
    }

    public void complete() throws InvalidTaskStateException {
        if(!isPending()){
            throw new InvalidTaskStateException("Only pending tasks can be completed");
        }
        this.state = TaskState.COMPLETED;
    }

    public void cancel() throws InvalidTaskStateException {
        if(isCancelled()){
            throw new InvalidTaskStateException("This task was already canceled before");
        }
        this.state = TaskState.CANCELLED;
    }

    public void reopen() throws InvalidTaskStateException {
        if(isPending()){
            throw new InvalidTaskStateException("This task is already pending");
        }

        this.state = TaskState.PENDING;
    }

    public void updateName(String name) throws NameException {
        if(name == null || name.isBlank()){
            throw new NameException("Task must have a name");
        }
        this.name = name;
    }

    public void updateDescription(String description){
        this.description = description;
    }
}
