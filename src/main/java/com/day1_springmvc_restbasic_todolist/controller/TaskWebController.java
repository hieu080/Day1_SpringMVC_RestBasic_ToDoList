package com.day1_springmvc_restbasic_todolist.controller;

import com.day1_springmvc_restbasic_todolist.dto.TaskRequest;
import com.day1_springmvc_restbasic_todolist.dto.TaskResponse;
import com.day1_springmvc_restbasic_todolist.enums.TaskStatus;
import com.day1_springmvc_restbasic_todolist.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskWebController {
    private final TaskService taskService;

    @GetMapping
    public String listTasks(@RequestParam(required = false) String status, Model model) {
        List<TaskResponse> tasks;
        if (status != null && !status.isEmpty()) {
            tasks = taskService.getTaskByStatus(TaskStatus.valueOf(status));
        } else {
            tasks = taskService.getAllTasks();
        }
        model.addAttribute("tasks", tasks);
        return "list";
    }

    @GetMapping("/create")
    public  String showCreateTaskForm(Model model){
        model.addAttribute("task", new TaskRequest());
        return "create";
    }

    @PostMapping("/create")
    public String createTask(@ModelAttribute("task") TaskRequest task){
        taskService.createTask(task);
        return  "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable Long id, Model model){
        TaskResponse task = taskService.getTaskById(id);
        model.addAttribute("task", task);
        return "edit";
    }

    @PostMapping("/edit/{id}")
    public String updateTask(@PathVariable Long id, @ModelAttribute("task") TaskRequest task){
        taskService.updateTask(id,task);
        return  "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return   "redirect:/tasks";
    }

    @GetMapping("/done/{id}")
    public String markDone(@PathVariable Long id){
        taskService.markTaskAsDone(id);
        return    "redirect:/tasks";
    }
}
