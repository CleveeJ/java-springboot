package com.willson.student_management.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public class Student {
    private UUID id;
    private String NIM;
    private String NamaDepan;
    private String NamaBelakang;
    private LocalDate TanggalLahir;

    public Student(UUID id, String NIM, String namaDepan, String namaBelakang, LocalDate tanggalLahir) {
        this.id = id;
        this.NIM = NIM;
        NamaDepan = namaDepan;
        NamaBelakang = namaBelakang;
        TanggalLahir = tanggalLahir;
    }

    public Student(String NIM, String namaDepan, String namaBelakang, LocalDate tanggalLahir) {
        this.id = null;
        this.NIM = NIM;
        NamaDepan = namaDepan;
        NamaBelakang = namaBelakang;
        TanggalLahir = tanggalLahir;
    }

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
