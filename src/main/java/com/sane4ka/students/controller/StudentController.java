package com.sane4ka.students.controller;

import com.sane4ka.students.model.Student;
import com.sane4ka.students.model.User;
import com.sane4ka.students.repository.StudentRepository;
import com.sane4ka.students.repository.SubjectRepository;
import com.sane4ka.students.repository.UserRepository;
import com.sane4ka.students.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    // Один метод для перегляду (фільтрує дані залежно від ролі)
    @GetMapping
    public String listStudents(Model model, Authentication authentication) {
        String username = authentication.getName();
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        List<Student> students = isAdmin ?
                studentService.findAll() :
                studentRepository.findAllByOwnerUsername(username);

        model.addAttribute("students", students);
        model.addAttribute("isAdmin", isAdmin);
        return "student-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("allSubjects", subjectRepository.findAll());
        return "student-form";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student, Authentication authentication) {
        // Знаходимо поточного юзера і робимо його власником студента
        User currentUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        student.setOwner(currentUser);
        studentService.save(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.delete(id);
        return "redirect:/students";
    }
}