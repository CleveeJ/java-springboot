package com.willson.student_management.infrastructure.repository;

import com.willson.student_management.infrastructure.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StudentJPA extends JpaRepository<StudentEntity, UUID> {
}
