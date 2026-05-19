package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository; // Заглушка для задач

    @Mock
    private UserRepository userRepository; // Заглушка для користувачів

    @InjectMocks
    private TaskService taskService; // Реальний сервіс, який ми тестуємо

    // Тест 1: Перевіряємо, чи правильно змінюється статус
    @Test
    public void shouldUpdateTaskStatusSuccessfully() {
        // 1. Дано: Створюємо тестову задачу
        Task mockTask = new Task();
        mockTask.setId(1L);
        mockTask.setStatus("NEW");

        // Вчимо заглушку: коли шукатимуть задачу з ID 1, поверни mockTask
        when(taskRepository.findById(1L)).thenReturn(Optional.of(mockTask));

        // 2. Дія: Викликаємо метод оновлення статусу
        taskService.updateTaskStatus(1L, "DONE");

        // 3. Перевірка: Статус має змінитися на DONE
        assertEquals("DONE", mockTask.getStatus());
        // Перевіряємо, чи метод save() був викликаний 1 раз
        verify(taskRepository, times(1)).save(mockTask);
    }

    // Тест 2: Перевіряємо отримання задач за email
    @Test
    public void shouldReturnTasksByUserEmail() {
        // 1. Дано
        String email = "test@gmail.com";
        User mockUser = new User();
        mockUser.setEmail(email);

        Task mockTask = new Task();
        mockTask.setTitle("Зробити курсову");

        // Вчимо заглушки
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(mockUser));
        when(taskRepository.findByUser(mockUser)).thenReturn(List.of(mockTask));

        // 2. Дія
        List<Task> result = taskService.getTasksByUserEmail(email);

        // 3. Перевірка
        assertEquals(1, result.size());
        assertEquals("Зробити курсову", result.get(0).getTitle());
    }
}