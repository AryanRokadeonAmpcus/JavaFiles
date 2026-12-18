package com.aryan.employeeHr.service;

import com.aryan.employeeHr.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> createAllemps(List<Employee> employee);

    List<Employee> getAllemps();

    Employee getByempid(long employee);

    Employee getByempName(String empName);

    Employee updateByempid(long empId, long empsalary);

}
