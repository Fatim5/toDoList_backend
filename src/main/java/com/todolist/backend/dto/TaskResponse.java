package com.todolist.backend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TaskResponse {
    private Long id;
    private String titre;
    private String description;
    private LocalDate dateEcheance;
    private boolean terminee;

    // getters & setters
}