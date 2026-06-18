package com.todolist.backend.controller;

import com.todolist.backend.service.ExternalTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/external-tasks")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ExternalTaskController {

    private final ExternalTaskService externalTaskService;

    @GetMapping
    public Object[] getExternalTasks() {
        return externalTaskService.getExternalTasks();
    }
}