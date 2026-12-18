package com.aryan.service.serviceImpl;

import com.aryan.Entity.Student;
import com.aryan.repository.StudentRepo;
import com.aryan.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StudentImpl implements StudentService {
    @Autowired
    private StudentRepo studentRepository;

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> createStudents(List<Student> students) {
        return studentRepository.saveAll(students);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(java.util.UUID studentId) {
        return studentRepository.findById(studentId).orElse(null);
    }

    public Student getStudentByName(String studentName) {
        return studentRepository.findByStudentName(studentName);
    }
    @Override
    public void deleteStudentById(UUID studentId) {

        if (studentRepository.existsById(studentId)) {

            studentRepository.deleteById(studentId);

        } else {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Student not found with ID: " + studentId);
        }
    }
    @Override
    public void deleteStudentsByIds(List<UUID> studentIds) {

        for (UUID studentId : studentIds) {

            if (studentRepository.existsById(studentId)) {

                studentRepository.deleteById(studentId);

            } else {

                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found with ID: " + studentId
                );
            }
        }
    }
    @Override
    public Student updateStudentAge(UUID studentId, Integer studentAge){
        Optional<Student> optionalStudent = studentRepository.findById(studentId);

        if (optionalStudent.isPresent()){
            Student student = optionalStudent.get();
            student.setStudentAge(studentAge);
            return studentRepository.save(student);
        }else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,  "Neet bgh re student ch nahi ahe");
        }
//    public Student updateStudentAge(UUID studentId, Integer studentAge) {
//
//        Student student = studentRepository.findById(studentId)
//                .orElseThrow(() -> new ResponseStatusException(
//                        HttpStatus.NOT_FOUND, "Student not found"));
//
//        student.setStudentAge(studentAge);
//
//        return studentRepository.save(student);
    }

}