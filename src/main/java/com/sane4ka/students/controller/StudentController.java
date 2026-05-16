package com.sane4ka.students.controller;

import com.sane4ka.students.model.Student;
import com.sane4ka.students.service.StudentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public String listStudents(Model model, @AuthenticationPrincipal OidcUser principal) {
        if (principal == null) {
            return "redirect:/login";
        }

        String username = principal.getPreferredUsername();

        // Перевірка ролі ADMIN у токені Keycloak
        boolean isAdmin = principal.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            // Адмін бачить абсолютно всіх студентів додатка
            model.addAttribute("students", studentService.getAllStudents());
        } else {
            // Кастомер бачить лише записи, де він є власником
            model.addAttribute("students", studentService.getStudentsByOwner(username));
        }

        model.addAttribute("username", principal.getFullName() != null ? principal.getFullName() : username);
        return "students";
    }

    @GetMapping("/students/add")
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());

        // Завантажуємо реальні 15 предметів із бази даних, створених Liquibase
        model.addAttribute("allSubjects", studentService.getAllSubjects());

        return "student-form";
    }

    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute("student") Student student, @AuthenticationPrincipal OidcUser principal) {
        if (principal != null) {
            // Записуємо текстовий логін з Keycloak у колонку owner_username
            student.setOwner(principal.getPreferredUsername());
        }

        studentService.save(student);
        return "redirect:/students";
    }
}