package com.todolist.backend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TaskRequest {
    private String titre;
    private String description;
    private LocalDate dateEcheance;
    private boolean terminee;

    // getters & setters
}