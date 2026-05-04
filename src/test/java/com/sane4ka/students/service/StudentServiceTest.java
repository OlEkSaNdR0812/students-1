package com.sane4ka.students.service;

import com.sane4ka.students.model.Student;
import com.sane4ka.students.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    @Test
    void testFindAll() {
        when(repository.findAll()).thenReturn(List.of());

        service.findAll();

        verify(repository).findAll();
    }

    @Test
    void testDelete() {
        service.delete(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void testSave() {
        Student s = new Student();
        service.save(s);

        verify(repository).save(s);
    }
}