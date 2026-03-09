package com.example.employee_management.exceptions;

public class EmployeeAlreadyPresentException extends RuntimeException {
    public EmployeeAlreadyPresentException(String message) {
        super(message);
    }

}
