package com.willson.student_management.presentation.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class SaveStudentRequest {
    @NotBlank
    private String NIM;
    @NotBlank
    private String NamaDepan;
    @NotBlank
    private String NamaBelakang;
    @NotNull
    private LocalDate TanggalLahir;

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
