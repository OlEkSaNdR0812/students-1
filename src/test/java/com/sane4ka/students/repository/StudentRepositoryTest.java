package com.sane4ka.students.repository;

import com.sane4ka.students.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void testSave() {
        Student s = new Student();
        s.setFullName("Test");
        s.setStudentIdCard("123");
        s.setCourse(2);

        Student saved = studentRepository.save(s);

        assertThat(saved.getId()).isNotNull();
    }
}