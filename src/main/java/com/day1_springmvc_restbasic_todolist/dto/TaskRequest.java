package com.day1_springmvc_restbasic_todolist.dto;

import com.day1_springmvc_restbasic_todolist.enums.TaskStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDateTime dueDate;
}
