package com.aryan.repository;

import com.aryan.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface StudentRepo  extends JpaRepository<Student, UUID> {

    Student findByStudentName(String studentName);
    }
