package com.day1_springmvc_restbasic_todolist.controller;

import com.day1_springmvc_restbasic_todolist.dto.TaskRequest;
import com.day1_springmvc_restbasic_todolist.dto.TaskResponse;
import com.day1_springmvc_restbasic_todolist.enums.TaskStatus;
import com.day1_springmvc_restbasic_todolist.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskRestController {
    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<TaskResponse>> listTasks(@RequestParam(required = false) String status) {
        List<TaskResponse> tasks;
        if (status != null && !status.isEmpty()) {
            tasks = taskService.getTaskByStatus(TaskStatus.valueOf(status));
        } else {
            tasks = taskService.getAllTasks();
        }
        return ResponseEntity.ok(tasks);
    }

    @PostMapping("/create")
    public ResponseEntity<TaskResponse> createTask(@RequestBody TaskRequest task){
        return  ResponseEntity.ok(taskService.createTask(task));
    }

    @PutMapping("/edit/{id}")
    public  ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @RequestBody TaskRequest task){
        return ResponseEntity.ok(taskService.updateTask(id, task));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<TaskResponse> deleteTask(@PathVariable Long id){
        return ResponseEntity.ok(taskService.deleteTask(id));
    }

    @PatchMapping("/{id}/done")
    public ResponseEntity<TaskResponse> markTaskAsDone(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.markTaskAsDone(id));
    }
}
