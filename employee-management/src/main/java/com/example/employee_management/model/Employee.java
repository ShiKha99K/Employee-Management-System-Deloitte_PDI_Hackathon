package com.example.employee_management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    // Validation for name, email, department, salary, and designation

    @NotBlank(message = "Name cannot be null or blank")
    @Size(min = 3, max = 40)
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only letters and spaces")
    private String name;

    @NotBlank(message = "Email cannot be null or blank")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Department cannot be null or blank")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Department must contain only letters and spaces")
    @Size(min = 2, max = 30)
    private String department;

    @NotBlank(message = "Salary cannot be null or blank")
    @Min(value = 0, message = "Salary must be a positive number")
    private double salary;

    @NotBlank(message = "Designation cannot be null or blank")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Designation must contain only letters and spaces")
    @Size(min = 2, max = 30)
    private String designation;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    // Constructors

    public Employee() {
    }

    public Employee(String name, String email, String department, double salary, String designation) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.designation = designation;
    }

    // toString method

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", designation='" + designation + '\'' +
                '}';
    }
}

