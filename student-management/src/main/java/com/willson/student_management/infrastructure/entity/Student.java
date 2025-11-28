package com.willson.student_management.infrastructure.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String NIM;
    private String NamaDepan;
    private String NamaBelakang;
    private LocalDate TanggalLahir;
}
