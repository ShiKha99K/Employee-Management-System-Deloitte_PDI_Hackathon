package com.example.employee_management.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.employee_management.exceptions.EmployeeAlreadyPresentException;
import com.example.employee_management.exceptions.EmployeeNotFoundException;
import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepo;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    // Get all employees with pagination

    public Page<Employee> getAllStudents(Pageable pagable) {
        Page<Employee> employees = employeeRepo.findAll(pagable);
        return employees;
    }

    // Get employee by id

    public Employee getEmployeeById(Long id) {
        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        return emp;
    }

    // Create new employee with duplicate email check

    public Employee creatEmployee(Employee emp) {
        Optional<Employee> existingEmployee = employeeRepo.findByEmail(emp.getEmail());
        if (existingEmployee.isPresent()) {
            throw new EmployeeAlreadyPresentException("Employee with email " + emp.getEmail() + " already exists");
        }
        Employee newEmp = employeeRepo.save(emp);
        return newEmp;
    }

    // Count total employees
    public int countTotalEmps() {
        int count = employeeRepo.countTotalEmps();
        return count;
    }

    // Update employee by id with NotFound check

    public Employee updateEmployee(Long id, Employee emp) {
        Employee existingEmp = employeeRepo.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        if (existingEmp != null) {
            existingEmp.setName(emp.getName());
            existingEmp.setEmail(emp.getEmail());
            existingEmp.setDepartment(emp.getDepartment());
            existingEmp.setSalary(emp.getSalary());
            existingEmp.setDesignation(emp.getDesignation());

            Employee updatedEmp = employeeRepo.save(existingEmp);
            return updatedEmp;
        }
        return null;
    }

    // Delete employee by id with NotFound check

    public boolean deleteEmployee(Long id) {
        Employee existingEmp = employeeRepo.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        if (existingEmp != null) {
            employeeRepo.delete(existingEmp);
            return true;
        }
        return false;
    }
}
