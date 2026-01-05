package com.example.ems;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Search feature ke liye magic line
    List<Employee> findByNameContainingIgnoreCase(String name);
}