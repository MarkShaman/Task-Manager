package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "REST API для Задач", description = "Методи для управління задачами у форматі JSON")
public class TaskRestController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    @Operation(summary = "Отримати всі задачі", description = "Повертає масив усіх задач, які є в базі даних")
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Знайти задачу за ID", description = "Повертає об'єкт задачі, якщо вона існує")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Створити нову задачу", description = "Приймає JSON з даними задачі та зберігає в БД")
    public Task createTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити задачу за ID")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }
}