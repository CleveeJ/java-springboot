package com.willson.student_management.infrastructure.repository;

import com.willson.student_management.infrastructure.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJPA extends JpaRepository<Student, Long> {
}
