package com.sane4ka.students;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class PasswordTest {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void checkPassword() {
        // Пароль, який ви вводите у формі
        String rawPassword = "password";

        // Хеш, який ми бачимо у ваших логах з бази даних
        String encodedPassword = "$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00dmReCXQsS9zG";

        // Перевірка відповідності
        boolean matches = passwordEncoder.matches(rawPassword, encodedPassword);

        System.out.println("\n========================================");
        System.out.println("DEBUG: Чи збігаються паролі? -> " + matches);
        System.out.println("========================================\n");
        System.out.println("НОВИЙ ХЕШ: " + passwordEncoder.encode("password"));
        // Тест пройде успішно, якщо matches == true
        assertTrue(matches, "Пароль не відповідає хешу! Перевірте налаштування PasswordEncoder.");
    }
}