package com.willson.student_management.presentation.dto;

import com.willson.student_management.domain.model.Student;

import java.time.LocalDate;
import java.util.UUID;

public class StudentResponse {
    private UUID id;
    private String NIM;
    private String NamaDepan;
    private String NamaBelakang;
    private LocalDate TanggalLahir;

    public StudentResponse(Student s) {
        this.id = s.getId();
        this.NIM = s.getNIM();
        NamaDepan = s.getNamaDepan();
        NamaBelakang = s.getNamaBelakang();
        TanggalLahir = s.getTanggalLahir();
    }

    public UUID getId() {
        return id;
    }

    public String getNIM() {
        return NIM;
    }

    public String getNamaDepan() {
        return NamaDepan;
    }

    public String getNamaBelakang() {
        return NamaBelakang;
    }

    public LocalDate getTanggalLahir() {
        return TanggalLahir;
    }
}
