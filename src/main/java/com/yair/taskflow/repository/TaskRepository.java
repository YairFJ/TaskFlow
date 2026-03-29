package com.yair.taskflow.repository;

import com.yair.taskflow.entity.Task;
import com.yair.taskflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}
