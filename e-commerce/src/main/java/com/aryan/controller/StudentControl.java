package com.aryan.controller;

import com.aryan.Entity.Student;
import com.aryan.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class StudentControl {
    @Autowired
    private StudentService studentService;

    @PostMapping("/createStudent")
    public List<Student> createStudent(@RequestBody List<Student> students) {
        return studentService.createStudents(students);
    }

    @GetMapping("/getAllStudents")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/getstudentById/{student_id}")
    public Student getStudentById(@PathVariable UUID student_id) {
        return studentService.getStudentById(student_id);
    }

    @GetMapping("/getStudentName/{studentName}")
    public Student getStudentByName(@PathVariable String studentName) {
        return studentService.getStudentByName(studentName);
    }
    @DeleteMapping("/del/{studentId}")
    public String deleteStudentById(@PathVariable UUID studentId){

        studentService.deleteStudentById(studentId);

        return "Student deleted successfully";
    }
    @DeleteMapping("/deleteMultiple")
    public String deleteMultipleStudents(
            @RequestBody List<UUID> studentIds) {

        studentService.deleteStudentsByIds(studentIds);

        return "Students deleted successfully";
    }
    @PatchMapping("/updateAge/{studentId}")
    public Student updateStudentAge(
            @PathVariable UUID studentId,
            @RequestBody Integer studentAge) {

        return studentService.updateStudentAge(studentId, studentAge);
    }
}


