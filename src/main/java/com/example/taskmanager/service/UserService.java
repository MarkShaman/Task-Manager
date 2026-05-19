package com.example.taskmanager.service;

import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(User user) {
        // Шифруємо пароль (тепер в базі не буде видно реальних паролів)
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER"); // Всім новим даємо стандартну роль
        userRepository.save(user);
    }
}