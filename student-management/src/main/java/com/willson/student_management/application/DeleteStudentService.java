package com.willson.student_management.application;

import com.willson.student_management.domain.repository.StudentRepository;

import java.util.UUID;

public class DeleteStudentService {
    final StudentRepository repo;

    public DeleteStudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public void execute(UUID id){
        repo.deleteById(id);
    }
}
