package com.nishok.employeeapi.service;

import com.nishok.employeeapi.dto.EmployeeDTO;
import com.nishok.employeeapi.model.Employee;
import com.nishok.employeeapi.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // Convert Entity to DTO
    private EmployeeDTO convertToDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setSalary(employee.getSalary());
        return dto;
    }

    // Convert DTO to Entity
    private Employee convertToEntity(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        return employee;
    }

    // GET all
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // GET by id
    public EmployeeDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        return convertToDTO(employee);
    }

    // GET by department
    public List<EmployeeDTO> getDepartmentEmployees(String department) {
        return employeeRepository.findByDepartment(department)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // POST
    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        Employee employee = convertToEntity(dto);
        return convertToDTO(employeeRepository.save(employee));
    }

    // PUT
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {
        Employee existing = employeeRepository.findById(id).orElse(null);
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setDepartment(dto.getDepartment());
        existing.setSalary(dto.getSalary());
        return convertToDTO(employeeRepository.save(existing));
    }

    // DELETE
    public String deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
        return "Employee deleted successfully!";
    }

    // Search by name
    public List<EmployeeDTO> searchByName(String name) {
        return employeeRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Salary range
    public List<EmployeeDTO> getEmployeesBySalaryRange(Double min, Double max) {
        return employeeRepository.findBySalaryBetween(min, max)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}
