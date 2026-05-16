package com.sane4ka.students.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor  // Обов'язковий для JPA
@AllArgsConstructor // Генерує конструктор з усіма параметрами для тестів/ініціалізації
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Збігається з назвою колонки name, яку створив Liquibase
    @Column(name = "name", nullable = false, unique = true)
    private String name;
}