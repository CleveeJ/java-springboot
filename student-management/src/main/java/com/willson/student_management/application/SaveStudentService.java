package com.willson.student_management.application;

import com.willson.student_management.domain.model.Student;
import com.willson.student_management.domain.repository.StudentRepository;

public class SaveStudentService {
    final StudentRepository repo;

    public SaveStudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student execute(Student student){
        return repo.save(student);
    }
}
