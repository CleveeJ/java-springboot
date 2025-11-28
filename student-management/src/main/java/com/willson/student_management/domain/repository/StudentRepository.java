package com.willson.student_management.domain.repository;

import com.willson.student_management.domain.model.Student;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudentRepository {
    List<Student> findAll();

    Optional<Student> findById(UUID id);

    Student save(Student student);

    void deleteById(UUID id);

    boolean existById(UUID id);
}
