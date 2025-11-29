package com.willson.student_management.presentation.dto;

import com.willson.student_management.domain.model.Student;

import java.time.LocalDate;
import java.util.UUID;

public class StudentResponse {
    private UUID id;
    private String NIM;
    private String NamaLengkap;
    private LocalDate TanggalLahir;

    public StudentResponse(Student s) {
        this.id = s.getId();
        this.NIM = s.getNIM();
        String depan = s.getNamaDepan() != null ? s.getNamaDepan() : "";
        String belakang = s.getNamaBelakang() != null ? s.getNamaBelakang() : "";

        this.NamaLengkap = (depan + " " + belakang).trim();
        this.TanggalLahir = s.getTanggalLahir();
    }

    public UUID getId() {
        return id;
    }

    public String getNIM() {
        return NIM;
    }

    public String getNamaLengkap() {
        return NamaLengkap;
    }

    public LocalDate getTanggalLahir() {
        return TanggalLahir;
    }
}
