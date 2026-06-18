package com.todolist.backend.service.impl;

import com.todolist.backend.entity.Task;
import com.todolist.backend.repository.TaskRepository;
import com.todolist.backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Tâche introuvable avec id : " + id)
                );
    }

    @Override
    public Task updateTask(Long id, Task task) {

        Task existingTask = getTaskById(id);

        existingTask.setTitre(task.getTitre());
        existingTask.setDescription(task.getDescription());
        existingTask.setDateEcheance(task.getDateEcheance());

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public Task markAsCompleted(Long id) {

        Task task = getTaskById(id);

        task.setTerminee(true);

        return taskRepository.save(task);
    }
}