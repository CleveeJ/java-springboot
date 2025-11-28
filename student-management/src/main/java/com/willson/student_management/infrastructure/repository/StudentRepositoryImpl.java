package com.willson.student_management.infrastructure.repository;

import com.willson.student_management.domain.model.Student;
import com.willson.student_management.domain.repository.StudentRepository;
import com.willson.student_management.infrastructure.entity.StudentEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class StudentRepositoryImpl implements StudentRepository {
    private final StudentJPA jpa;

    public StudentRepositoryImpl(StudentJPA jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Student> findAll() {
        return jpa.findAll()
                .stream()
                .map(this::toDomain)  // ← dipanggil di sini
                .toList();
    }

    @Override
    public Optional<Student> findById(UUID id) {
        return jpa.findById(id)
                .map(this::toDomain);
    }

    @Override
    public Student save(Student student) {
        StudentEntity entity = toEntity(student);
        StudentEntity saved = jpa.save(entity);
        return toDomain(saved);
    }

    @Override
    public void deleteById(UUID id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existById(UUID id) {
        return jpa.existsById(id);
    }

    private Student toDomain(StudentEntity e) {
        return new Student(
                e.getId(),
                e.getNIM(),
                e.getNamaDepan(),
                e.getNamaBelakang(),
                e.getTanggalLahir()
        );
    }

    private StudentEntity toEntity(Student user) {
        StudentEntity e = new StudentEntity();
        e.setId(user.getId());
        e.setNIM(user.getNIM());
        e.setNamaDepan(user.getNamaDepan());
        e.setNamaBelakang(user.getNamaBelakang());
        e.setTanggalLahir(user.getTanggalLahir());
        return e;
    }
}
