package com.example.taskmanager.controller;

import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import com.example.taskmanager.service.TaskService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final TaskService taskService;

    public AdminController(UserRepository userRepository, TaskRepository taskRepository, TaskService taskService) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.taskService = taskService;
    }

    @GetMapping("/admin")
    public String adminPanel(@AuthenticationPrincipal OAuth2User principal, Model model) {
        // Дістаємо ваш email з GitHub
        String email = principal.getAttribute("email");
        if (email == null) {
            email = principal.getAttribute("login"); // запасний варіант
        }

        // Шукаємо вас у базі
        User user = taskService.getOrCreateUser(email);

        // Перевіряємо, чи ви Адмін (безпека!)
        if (!"ROLE_ADMIN".equals(user.getRole())) {
            return "redirect:/tasks"; // Якщо це звичайний юзер, викидаємо його геть
        }

        // Якщо все ок, збираємо статистику (вбудовані методи JPA .count())
        model.addAttribute("totalUsers", userRepository.count());
        model.addAttribute("totalTasks", taskRepository.count());

        model.addAttribute("allUsers", userRepository.findAll());

        return "admin";
    }
}