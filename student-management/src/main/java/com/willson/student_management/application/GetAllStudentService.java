package com.willson.student_management.application;

import com.willson.student_management.domain.model.Student;
import com.willson.student_management.domain.repository.StudentRepository;
import com.willson.student_management.infrastructure.repository.StudentRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllStudentService {
    final StudentRepository repo;

    public GetAllStudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> execute(){
        return repo.findAll();
    }
}
