package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();

    // creating a list of employees for testing purposes
    public EmployeeService() {
        employees.add(new EmployeeImpl(
                UUID.randomUUID(),
                "Jenna",
                "Fonsing",
                90000,
                20,
                "Software Engineer",
                "jfonsing@reliaquest.com",
                Instant.now()));
        employees.add(new EmployeeImpl(
                UUID.randomUUID(), "Brian", "Murphy", 500000, 50, "CEO", "bmurphy@reliaquest.com", Instant.now()));
        employees.add(new EmployeeImpl(
                UUID.randomUUID(),
                "Jitin",
                "Patel",
                150000,
                35,
                "Senior Development Manager",
                "jpatel@reliaquest.com",
                Instant.now()));
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Optional<Employee> getEmployeeByUuid(UUID id) {
        return employees.stream().filter(e -> e.getUuid().equals(id)).findFirst();
    }

    public Employee createEmployee(Employee e) {
        Employee newEmployee = new EmployeeImpl(
                UUID.randomUUID(),
                e.getFirstName(),
                e.getLastName(),
                e.getSalary(),
                e.getAge(),
                e.getJobTitle(),
                e.getEmail(),
                Instant.now());
        employees.add(newEmployee);
        return newEmployee;
    }
}
