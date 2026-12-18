package com.aryan.student_Management_System.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
@Data
@Entity
@Table (name = "students")
public class Student{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;
    private String studentFirstName;
    private String studentLastName;
    private long studentRollNo;
    private String studentEmail;
    private String course;

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public String getStudentFirstName() {
        return studentFirstName;
    }

    public void setStudentFirstName(String studentFirstName) {
        this.studentFirstName = studentFirstName;
    }

    public String getStudentLastName() {
        return studentLastName;
    }

    public void setStudentLastName(String studentLastName) {
        this.studentLastName = studentLastName;
    }

    public long getStudentRollNo() {
        return studentRollNo;
    }

    public void setStudentRollNo(long studentRollNo) {
        this.studentRollNo = studentRollNo;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String   toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentFirstName='" + studentFirstName + '\'' +
                ", studentLastName='" + studentLastName + '\'' +
                ", studentRollNo=" + studentRollNo +
                ", studentEmail='" + studentEmail + '\'' +
                ", course='" + course + '\'' +
                '}';
    }

    public Student(long studentId, String studentFirstName, String studentLastName, long studentRollNo, String studentEmail, String course) {
        this.studentId = studentId;
        this.studentFirstName = studentFirstName;
        this.studentLastName = studentLastName;
        this.studentRollNo = studentRollNo;
        this.studentEmail = studentEmail;
        this.course = course;
    }
}
