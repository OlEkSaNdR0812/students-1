package com.sane4ka.students;

import com.sane4ka.students.model.Student;
import com.sane4ka.students.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StudentE2ETest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void fullCrudFlowTest() {

        Student student = new Student();
        student.setFullName("E2E Test");
        student.setStudentIdCard("99999");
        student.setCourse(3);

        student = studentRepository.save(student);

        ResponseEntity<String> response =
                restTemplate.getForEntity("/students", String.class);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).contains("E2E Test");

        List<Student> students = studentRepository.findAll();
        assertThat(students).extracting(Student::getFullName)
                .contains("E2E Test");

        studentRepository.deleteById(student.getId());

        List<Student> afterDelete = studentRepository.findAll();
        assertThat(afterDelete).doesNotContain(student);
    }
}