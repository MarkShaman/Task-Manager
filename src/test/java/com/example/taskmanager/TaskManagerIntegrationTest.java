package com.example.taskmanager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean; // <-- Ось цей новий сучасний імпорт
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TaskManagerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    // Використовуємо нову анотацію замість застарілої @MockBean
    @MockitoBean
    private ClientRegistrationRepository clientRegistrationRepository;

    @Test
    void shouldRedirectToLoginWhenAnonymousUserAccessesTasks() throws Exception {
        // Перевірка: анонімний користувач не має доступу до /tasks
        mockMvc.perform(get("/tasks"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    void shouldFailLoginWithWrongCredentials() throws Exception {
        // Перевірка: неправильний пароль
        mockMvc.perform(formLogin().user("wrong@mail.com").password("wrongpass"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"));
    }

    @Test
    void shouldRegisterNewUserSuccessfully() throws Exception {
        // Перевірка: реєстрація проходить успішно
        mockMvc.perform(post("/register")
                        .param("email", "testuser@mail.com")
                        .param("password", "password123")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }
}