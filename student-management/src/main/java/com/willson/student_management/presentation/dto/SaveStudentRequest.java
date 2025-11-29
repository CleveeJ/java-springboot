package com.willson.student_management.presentation.dto;

import com.willson.student_management.domain.model.Student;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.UUID;

public class SaveStudentRequest {

    @NotBlank
    private String NIM;

    @NotBlank
    private String NamaLengkap;

    @NotNull
    private LocalDate TanggalLahir;

    public Student toDomain(UUID id) {
        String[] parts = NamaLengkap.trim().split(" ");

        String depan;
        String belakang;

        if (parts.length == 1) {
            depan = parts[0];
            belakang = null;
        } else {
            belakang = parts[parts.length - 1];
            depan = String.join(" ",
                    java.util.Arrays.copyOf(parts, parts.length - 1));
        }

        return new Student(id, NIM, depan, belakang, TanggalLahir);
    }

    public String getNIM() {
        return NIM;
    }

    public void setNIM(String NIM) {
        this.NIM = NIM;
    }

    public String getNamaLengkap() {
        return NamaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        NamaLengkap = namaLengkap;
    }

    public LocalDate getTanggalLahir() {
        return TanggalLahir;
    }

    public void setTanggalLahir(LocalDate tanggalLahir) {
        TanggalLahir = tanggalLahir;
    }
}
