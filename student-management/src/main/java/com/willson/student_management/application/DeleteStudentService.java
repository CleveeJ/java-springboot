package com.willson.student_management.application;

import com.willson.student_management.domain.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteStudentService {
    final StudentRepository repo;

    public DeleteStudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public boolean execute(UUID id){
        if (repo.existById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
