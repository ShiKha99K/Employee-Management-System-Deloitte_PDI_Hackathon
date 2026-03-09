package com.example.employee_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.employee_management.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

    // Find by email for duplicate check
    public Optional<Employee> findByEmail(String email);

    @Query(value = "SELECT COUNT(*) FROM employee", nativeQuery = true)
    public int countTotalEmps();
}
