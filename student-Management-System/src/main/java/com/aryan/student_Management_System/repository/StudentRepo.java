package com.aryan.student_Management_System.repository;


import com.aryan.student_Management_System.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StudentRepo extends
    JpaRepository<Student, Long>,
        JpaSpecificationExecutor<Student>{
}
