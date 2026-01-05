package com.example.ems;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    // 1. Save or Update Employee
    public Employee saveEmployee(Employee emp) {
        return repo.save(emp);
    }

    // 2. Get All Employees
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    // 3. Search Employee by Name
    public List<Employee> searchEmployee(String keyword) {
        return repo.findByNameContainingIgnoreCase(keyword);
    }

    // 4. Delete Employee by ID
    public void deleteEmployee(Long id) {
        repo.deleteById(id);
    }

    // 5. Get Single Employee by ID (Edit ke liye)
    public Employee getEmployeeById(Long id) {
        return repo.findById(id).orElse(null);
    }
}