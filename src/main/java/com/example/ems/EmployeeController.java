package com.example.ems;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employee")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // API: Add New
    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee emp) {
        return service.saveEmployee(emp);
    }

    // API: Get All
    @GetMapping("/all")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    // API: Search
    @GetMapping("/search/{name}")
    public List<Employee> search(@PathVariable String name) {
        return service.searchEmployee(name);
    }

    // API: Delete
    @DeleteMapping("/delete/{id}")
    public void deleteEmp(@PathVariable Long id) {
        service.deleteEmployee(id);
    }

    // API: Get Single Employee (For Edit)
    @GetMapping("/{id}")
    public Employee getEmpById(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    // API: Update Employee
    @PutMapping("/update")
    public Employee updateEmp(@RequestBody Employee emp) {
        return service.saveEmployee(emp);
    }
}