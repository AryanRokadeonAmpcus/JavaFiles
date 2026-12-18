package com.aryan.employeeHr.controller;


import com.aryan.employeeHr.entity.Employee;
import com.aryan.employeeHr.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/emp")
public class EmployeeController {
@Autowired
    private EmployeeService employeeService;

    @PostMapping("/createEmployee")
    public List<Employee>createAllemps(@RequestBody List<Employee> employee){
        return employeeService.createAllemps(employee);
}

@GetMapping("/getAllEmployee")
    public List<Employee>getAllemps(){
      return employeeService.getAllemps();
}
    @GetMapping("/getByempId/{empId}")
    public Employee getByempid(@PathVariable long empId){
        return employeeService.getByempid(empId);
}
    @PutMapping("/updateByempId/{empId}")
    public Employee updateByempid(
            @PathVariable long empId,
            @PathVariable long empsalary) {
        return employeeService.updateByempid(empId, empsalary);
    }
    @GetMapping("/getByempName/{empName}")
    public Employee getByempName(@PathVariable String empName) {
        return employeeService.getByempName(empName);
    }
}
