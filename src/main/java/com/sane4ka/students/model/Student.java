package com.sane4ka.students.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String studentIdCard;
    private int course;

    @Column(name = "owner_username")
    private String owner;

    // Геттер і сеттер можна видалити, якщо у вас стоїть анотація @Data від Lombok.
    // Але якщо хочете залишити їх явними — це теж абсолютно нормально:
    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getOwner() {
        return owner;
    }

    @ManyToMany
    @JoinTable(
            name = "student_subjects",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private List<Subject> subjects;
}