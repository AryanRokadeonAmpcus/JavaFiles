package com.aryan.employeeHr.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employee")
public class Employee {

    @Id
    private long empId;

    private String empName;
    private long empSalary;
    private String empRole;

//
//  public void setEmpName(String empName){
//      this.empName = empName;
//  }
//
//  public String getEmpName(){
//      return empName;
//  }
//
//  public void setEmpSalary(long empSalary){
//      this.empSalary = empSalary;
//  }
//
//  public long getEmpSalary(){
//      return empSalary;
//  }
//
//  public void setEmpId(long empId){
//      this.empId = empId;
//  }
//
//  public long getEmpId(){
//      return empId;
//  }
//
//  public void setRole(String role){
//      this.empRole = empRole;
//  }
//
//  public String getEmpRole(){
//      return empRole;
  }


