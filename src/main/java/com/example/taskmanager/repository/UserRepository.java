package com.example.taskmanager.repository;

import com.example.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Цей метод Spring реалізує сам: він буде шукати користувача за email-ом
    Optional<User> findByEmail(String email);

}