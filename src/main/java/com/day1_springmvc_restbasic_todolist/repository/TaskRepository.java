package com.day1_springmvc_restbasic_todolist.repository;

import com.day1_springmvc_restbasic_todolist.entity.Task;
import com.day1_springmvc_restbasic_todolist.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);
}
