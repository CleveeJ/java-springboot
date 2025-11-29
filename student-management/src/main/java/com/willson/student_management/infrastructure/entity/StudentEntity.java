package com.willson.student_management.infrastructure.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "students")
public class StudentEntity {
    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;
    private String NIM;
    private String NamaDepan;
    @Column(nullable = true)
    private String NamaBelakang;
    private LocalDate TanggalLahir;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNIM() {
        return NIM;
    }

    public void setNIM(String NIM) {
        this.NIM = NIM;
    }

    public String getNamaDepan() {
        return NamaDepan;
    }

    public void setNamaDepan(String namaDepan) {
        NamaDepan = namaDepan;
    }

    public String getNamaBelakang() {
        return NamaBelakang;
    }

    public void setNamaBelakang(String namaBelakang) {
        NamaBelakang = namaBelakang;
    }

    public LocalDate getTanggalLahir() {
        return TanggalLahir;
    }

    public void setTanggalLahir(LocalDate tanggalLahir) {
        TanggalLahir = tanggalLahir;
    }
}
