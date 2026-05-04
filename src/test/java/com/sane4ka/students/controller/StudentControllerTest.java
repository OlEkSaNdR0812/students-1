package com.sane4ka.students.controller;

import com.sane4ka.students.model.Student;
import com.sane4ka.students.repository.SubjectRepository;
import com.sane4ka.students.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @MockBean
    private SubjectRepository subjectRepository;

    @Test
    void shouldReturnStudentListPage() throws Exception {
        when(studentService.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(view().name("student-list"))
                .andExpect(model().attributeExists("students"));
    }

    @Test
    void shouldSaveStudent() throws Exception {
        mockMvc.perform(post("/students/save")
                        .param("fullName", "Іван Петренко")
                        .param("studentIdCard", "12345")
                        .param("course", "2"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/students"));

        verify(studentService, times(1)).save(any(Student.class));
    }

    @Test
    void shouldDeleteStudent() throws Exception {
        mockMvc.perform(get("/students/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/students"));

        verify(studentService, times(1)).delete(1L);
    }
}