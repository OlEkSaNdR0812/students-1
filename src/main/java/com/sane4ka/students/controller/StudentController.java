package com.sane4ka.students.controller;

import com.sane4ka.students.model.Student;
import com.sane4ka.students.service.StudentService;
import com.sane4ka.students.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private SubjectRepository subjectRepository;

    // 1. Перегляд усіх студентів
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.findAll());
        return "student-list";
    }

    // 2. Форма додавання нового студента
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("allSubjects", subjectRepository.findAll());
        return "student-form";
    }

    // 3. Збереження студента
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.save(student);
        return "redirect:/students";
    }

    // 4. Видалення студента
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.delete(id);
        return "redirect:/students";
    }
}