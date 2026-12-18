package com.aryan.student_Management_System.service;

import com.aryan.student_Management_System.entity.Student;
import com.aryan.student_Management_System.entity.StudentDivision;

import java.util.List;

public interface StudentService {
    Student createStudent(Student student);
    Student getStudentById();
    Student getStudentByName(String studentFirstName, String studentLastName);
    Student updateStudent(Long studentId, Student student);
    Student updateByStudentName(String studentLastName,String studentFirstName, Student student);
    List<Student> createAllStudent(List<Student> student);
    List<Student> getAllStudent();
    void deleteStudent(Long studentId);
    void deleteStudentByIds(List<Student>studentId);
    List<Student> searchStudent(
            String studentFirstName,
            String studentLastName,
            long studentId,
            long studentRollNo,
            String studentEmail,
            String course);
Student updateDivision(Long studentId, StudentDivision studentDivision);
//
//Page<StudentResponseDto> getStudent(
//        int page,
//        int size,
//        String sortBy,
//        String direction
//);

}
