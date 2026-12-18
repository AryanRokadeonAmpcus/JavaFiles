package com.aryan.employeeHr.serviceImpl;

import com.aryan.employeeHr.entity.Employee;
import com.aryan.employeeHr.repository.EmpRepository;
import com.aryan.employeeHr.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmpRepository empRepository;

    // Create multiple employees
    @Override
    public List<Employee> createAllemps(List<Employee> employee) {
        return empRepository.saveAll(employee);
    }

    // Get all employees
    @Override
    public List<Employee> getAllemps() {
        return empRepository.findAll();
    }

    // Get employee by ID
    @Override
    public Employee getByempid(long empId) {
        return empRepository.findById(empId).orElse(null);
    }

    // Get employee by name
    @Override
    public Employee getByempName(String empName) {
        return empRepository.findByempName(empName);
    }

    // Update employee salary by ID
    @Override
    public Employee updateByempid(long empId, long empsalary) {

        Employee person = empRepository.findById(empId)
                .orElseThrow(() -> new RuntimeException(
                        "Employee not found with id: " + empId));

        person.setEmpSalary(empsalary);

        return empRepository.save(person);
    }
}