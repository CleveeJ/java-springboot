package com.willson.student_management.application;

import com.willson.student_management.domain.model.Student;
import com.willson.student_management.domain.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class SaveStudentService {
    final StudentRepository repo;

    public SaveStudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student execute(Student student) {
        if (student.getId() == null) {
            student.setId(UUID.randomUUID());
        }
        return repo.save(student);
    }
}
