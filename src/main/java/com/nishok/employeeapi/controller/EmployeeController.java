package com.nishok.employeeapi.controller;

import com.nishok.employeeapi.dto.EmployeeDTO;
import com.nishok.employeeapi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // GET all
    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // GET by id
    @GetMapping("/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    // GET by department
    @GetMapping("/department/{department}")
    public List<EmployeeDTO> getDepartmentEmployees(@PathVariable String department) {
        return employeeService.getDepartmentEmployees(department);
    }

    // POST
    @PostMapping("/addNewEmployee")
    public EmployeeDTO createEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        return employeeService.createEmployee(employeeDTO);
    }

    // PUT
    @PutMapping("/{id}")
    public EmployeeDTO updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDTO employeeDTO) {
        return employeeService.updateEmployee(id, employeeDTO);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        return employeeService.deleteEmployee(id);
    }

    // Search by name
    @GetMapping("/search")
    public List<EmployeeDTO> searchByName(@RequestParam String name) {
        return employeeService.searchByName(name);
    }

    // Salary range
    @GetMapping("/salary")
    public List<EmployeeDTO> getEmployeesBySalaryRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        return employeeService.getEmployeesBySalaryRange(min, max);
    }
}