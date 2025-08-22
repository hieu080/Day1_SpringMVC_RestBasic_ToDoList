package com.day1_springmvc_restbasic_todolist.service.impl;

import com.day1_springmvc_restbasic_todolist.dto.TaskRequest;
import com.day1_springmvc_restbasic_todolist.dto.TaskResponse;
import com.day1_springmvc_restbasic_todolist.entity.Task;
import com.day1_springmvc_restbasic_todolist.enums.ErrorCode;
import com.day1_springmvc_restbasic_todolist.enums.TaskStatus;
import com.day1_springmvc_restbasic_todolist.exception.AppException;
import com.day1_springmvc_restbasic_todolist.mapper.TaskMapper;
import com.day1_springmvc_restbasic_todolist.repository.TaskRepository;
import com.day1_springmvc_restbasic_todolist.service.TaskService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    public TaskResponse createTask(TaskRequest request) {
        try {
            TaskStatus.valueOf(request.getStatus().toString().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new AppException(ErrorCode.TODO_CONFLICT);
        }
        Task task = taskMapper.toEntity(request);
        Task savedTask = taskRepository.save(task);
        return  taskMapper.toResponse(savedTask);
    }

    @Override
    public List<TaskResponse> getAllTasks() {
        List<TaskResponse> taskResponses = taskRepository.findAll().stream().map(taskMapper::toResponse).toList();
        return  taskResponses;
    }

    @Override
    public TaskResponse getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.TODO_NOT_FOUND));
        return  taskMapper.toResponse(task);
    }

    @Override
    public List<TaskResponse> getTaskByStatus(TaskStatus status){
        return   taskRepository.findByStatus(status).stream().map(taskMapper::toResponse).toList();
    }

    @Override
    public TaskResponse updateTask(Long id, TaskRequest request) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.TODO_NOT_FOUND, "Task not found with id: " + id));

        try {
            TaskStatus.valueOf(request.getStatus().toString().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new AppException(ErrorCode.TODO_CONFLICT);
        }

        existingTask.setTitle(request.getTitle());
        existingTask.setDescription(request.getDescription());
        existingTask.setStatus(request.getStatus());
        existingTask.setDueDate(request.getDueDate());
        Task updatedTask = taskRepository.save(existingTask);
        return  taskMapper.toResponse(updatedTask);
    }

    @Transactional
    @Override
    public TaskResponse deleteTask(Long id) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.TODO_NOT_FOUND, "Task not found with id: " + id));
        taskRepository.delete(existingTask);
        return taskMapper.toResponse(existingTask);
    }

    @Override
    public TaskResponse markTaskAsDone(Long id) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.TODO_NOT_FOUND, "Task not found with id: " + id));
        existingTask.done();

        Task updatedTask = taskRepository.save(existingTask);
        return taskMapper.toResponse(updatedTask);
    }
}
