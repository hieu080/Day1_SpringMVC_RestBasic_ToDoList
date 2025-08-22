package com.day1_springmvc_restbasic_todolist.service;

import com.day1_springmvc_restbasic_todolist.dto.TaskRequest;
import com.day1_springmvc_restbasic_todolist.dto.TaskResponse;
import com.day1_springmvc_restbasic_todolist.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskService {
    TaskResponse createTask(TaskRequest request);

    List<TaskResponse> getAllTasks();

    TaskResponse getTaskById(Long id);

    List<TaskResponse> getTaskByStatus(TaskStatus status);

    TaskResponse updateTask(Long id, TaskRequest request);

    TaskResponse deleteTask(Long id);

    TaskResponse markTaskAsDone(Long id);;
}