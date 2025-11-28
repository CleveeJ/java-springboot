package com.willson.student_management.application;

import com.willson.student_management.domain.model.Student;
import com.willson.student_management.domain.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetByIdStudentService {
    final StudentRepository repo;

    public GetByIdStudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student execute(UUID id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }
}
