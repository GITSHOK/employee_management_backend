package com.nishok.employeeapi.repository;

import com.nishok.employeeapi.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartment(String department);
    // Search by name (case insensitive)
    List<Employee> findByNameContainingIgnoreCase(String name);

    //Salary range
    List<Employee> findBySalaryBetween(Double min, Double max);
}
