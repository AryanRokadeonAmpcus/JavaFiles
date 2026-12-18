package com.aryan.employeeHr.repository;

import com.aryan.employeeHr.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpRepository extends JpaRepository<Employee, Long> {

    Employee findByempName(String empName);

}