package com.sane4ka.students.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
public class AdminController {

    /**
     * Показує сторінку реєстрації користувача (GET /admin/add-customer)
     */
    @GetMapping("/add-customer")
    public String addCustomerForm() {
        return "add-customer";
    }

    /**
     * Обробляє натискання кнопки "Створити акаунт" (POST /admin/add-customer)
     * Працює без сервісу — приймає параметри й перенаправляє
     */
    @PostMapping("/add-customer")
    public String processAddCustomer(@RequestParam("username") String username,
                                     @RequestParam("password") String password) {

        // Тимчасово виводимо дані в консоль, щоб переконатися, що форма працює
        System.out.println("LOG: Отримано запит на створення користувача через форму:");
        System.out.println("Username: " + username);
        System.out.println("Password: [ЗАХИЩЕНО]");

        // Тут у майбутньому може бути виклик Keycloak Admin Client API

        // Перенаправляємо користувача, уникаючи помилки 405
        return "redirect:/students";
    }
}