package com.example.taskmanager.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private String status;

    // 👇 ВАШІ НОВІ ПОЛЯ ТЕПЕР ТУТ, ВСЕРЕДИНІ КЛАСУ 👇
    private String priority; // Пріоритет задачі
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline; // Дедлайн

    // Зв'язок: у одного користувача може бути багато задач
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}