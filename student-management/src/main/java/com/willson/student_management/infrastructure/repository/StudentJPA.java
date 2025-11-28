package com.willson.student_management.infrastructure.repository;

import com.willson.student_management.infrastructure.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJPA extends JpaRepository<User, Long> {
}
