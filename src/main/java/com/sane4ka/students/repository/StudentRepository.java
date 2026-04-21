package com.sane4ka.students.repository;

import com.sane4ka.students.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Обов'язково!
public interface StudentRepository extends JpaRepository<Student, Long> {
}