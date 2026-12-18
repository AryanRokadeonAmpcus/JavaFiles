package com.aryan.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;
//@AllArgsConstructor
//@NoArgsConstructor
@Entity
@Table(name = "student")
public class Student {

    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID studentId;
    private Integer studentAge;
    private String studentName;

    private String studentDep;


    public void setStudentId(UUID studentId) {
        this.studentId = studentId;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentDep() {
        return studentDep;
    }

    public void setStudentDep(String studentDep) {
        this.studentDep = studentDep;
    }
}
