package com.sane4ka.students.service;

import com.sane4ka.students.model.Student;
import com.sane4ka.students.model.Subject;
import com.sane4ka.students.repository.StudentRepository;
import com.sane4ka.students.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    public StudentService(StudentRepository studentRepository, SubjectRepository subjectRepository) {
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    // Змінено назву або додано аліас для контролера (Адмін бачить усіх)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Класичний метод, який у вас уже був (можна залишити)
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    // НОВИЙ МЕТОД: Розмежування даних (Customer бачить лише своїх)
    public List<Student> getStudentsByOwner(String username) {
        return studentRepository.findByOwner(username);
    }

    public void save(Student student) {
        studentRepository.save(student);
    }

    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
}