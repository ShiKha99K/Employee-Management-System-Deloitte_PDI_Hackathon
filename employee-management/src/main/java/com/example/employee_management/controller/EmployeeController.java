package com.example.employee_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee_management.model.Employee;
import com.example.employee_management.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // The controller methods for handling HTTP requests will be implemented here,
    // such as:
    // - GET /employees (with pagination)
    // - GET /employees/{id}
    // - POST /employees
    // - PUT /employees/{id}
    // - GET /employees/count
    // - DELETE /employees/{id}
    // Each method will call the corresponding service methods and return
    // appropriate HTTP responses.

    @GetMapping(value = { "", "/" })
    public ResponseEntity<?> getAllEmployees(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        Pageable pageable = PageRequest.of(page, size,
                sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending());
        Page<Employee> employees = employeeService.getAllStudents(pageable);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id) {
        Employee emp = employeeService.getEmployeeById(id);
        if (emp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(emp);
    }

    @PostMapping("")
    public ResponseEntity<?> createEmployee(@RequestBody @Valid Employee emp) {
        Employee newEmp = employeeService.creatEmployee(emp);
        if (newEmp == null) {
            return ResponseEntity.badRequest().body("Failed to create employee. Please check the input data.");
        }
        return ResponseEntity.ok(newEmp);
    }

    @PutMapping("updateById/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody @Valid Employee emp) {
        Employee updatedEmp = employeeService.updateEmployee(id, emp);
        if (updatedEmp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedEmp);
    }

    @DeleteMapping("deleteById/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        boolean isDeleted = employeeService.deleteEmployee(id);
        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Employee with id " + id + " deleted successfully");
    }

    @GetMapping("/count")
    public ResponseEntity<?> countTotalEmployees() {
        int count = employeeService.countTotalEmps();
        return ResponseEntity.ok(count);
    }

    // Examples of other endpoints that can be added in the future:
    // - GET /employees/search?name={name} - Search employees by name

}
