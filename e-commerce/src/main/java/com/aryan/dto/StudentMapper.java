package com.aryan.dto;


import com.aryan.Entity.Student;

public class StudentMapper {


    // Request DTO to Entity
    public static Student toEntity(ProductRequestDto dto) {
        Student student = new Student();
        student.setStudentName(dto.getStudentName());

    }
}

