package com.aryan.service;

import com.aryan.Entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface  StudentService {

    Student createStudent(Student student);

    List<Student> createStudents(List<Student> students);
    List<Student> getAllStudents();

    Student getStudentById(UUID studentId);

    Student getStudentByName(String studentName);

    void deleteStudentById(UUID studentId);

    void deleteStudentsByIds(List<UUID> studentIds);

    Student updateStudentAge(UUID studentId, Integer studentAge);
}
