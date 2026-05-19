package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
    public String listTasks(Model model, Principal principal) { // Principal зберігає дані залогіненого користувача
        // principal.getName() повертає email поточного користувача
        model.addAttribute("tasks", taskService.getTasksByUserEmail(principal.getName()));
        return "tasks";
    }

    @PostMapping("/tasks")
    public String addTask(@ModelAttribute Task task, Principal principal) {
        task.setStatus("NEW");
        // Зберігаємо задачу і передаємо email користувача, який її створив
        taskService.saveTask(task, principal.getName());
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        taskService.updateTaskStatus(id, status);
        return "redirect:/tasks";
    }
}