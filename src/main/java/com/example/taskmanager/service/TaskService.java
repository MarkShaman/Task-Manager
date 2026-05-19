package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // 🌟 НОВИЙ МЕТОД: Шукає користувача, а якщо немає - створює його!
    public User getOrCreateUser(String email) {
        User user = userRepository.findByEmail(email).orElseGet(() -> {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setPassword("OAUTH2_DUMMY_PASSWORD");
            newUser.setRole("ROLE_USER"); // 👤 Всі нові користувачі тепер звичайні юзери
            return userRepository.save(newUser);
        });

        // 👑 Вставте ваш ТОЧНИЙ логін з таблички між лапками:
        String myAdminLogin = "MarkShaman";

        if (myAdminLogin.equals(email) && !"ROLE_ADMIN".equals(user.getRole())) {
            user.setRole("ROLE_ADMIN");
            userRepository.save(user);
        }

        return user;
    }

    // Оновлений метод діставання задач
    public List<Task> getTasksByUserEmail(String email) {
        User user = getOrCreateUser(email); // Використовуємо наш новий розумний метод
        return taskRepository.findByUser(user);
    }

    // Оновлений метод збереження задачі
    public void saveTask(Task task, String email) {
        User user = getOrCreateUser(email); // Використовуємо наш новий розумний метод
        task.setUser(user);
        taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public void updateTaskStatus(Long id, String newStatus) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        task.setStatus(newStatus);
        taskRepository.save(task);
    }
}