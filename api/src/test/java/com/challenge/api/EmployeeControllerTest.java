package com.challenge.api.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.service.EmployeeService;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_returnsListOfEmployees() throws Exception {
        Employee mockEmployee = new EmployeeImpl(
                UUID.randomUUID(), "Bob", "Smith", 150000, 30, "Marketing", "bsmith@reliaquest.com", Instant.now());
        when(employeeService.getAllEmployees()).thenReturn(List.of(mockEmployee));

        mockMvc.perform(get("/api/v1/employee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("Bob"));
    }

    @Test
    void getEmployeeByUuid_returnsSingleEmployee() throws Exception {
        UUID id = UUID.randomUUID();
        Employee mockEmployee =
                new EmployeeImpl(id, "Bob", "Smith", 150000, 30, "Marketing", "bsmith@reliaquest.com", Instant.now());
        when(employeeService.getEmployeeByUuid(id)).thenReturn(java.util.Optional.of(mockEmployee));

        mockMvc.perform(get("/api/v1/employee/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Bob"));
    }

    @Test
    void createEmployee_returnsCreatedEmployee() throws Exception {
        Employee created = new EmployeeImpl(
                UUID.randomUUID(), "Jake", "Brown", 100000, 48, "HR", "jbrown@reliaquest.com", Instant.now());
        when(employeeService.createEmployee(org.mockito.ArgumentMatchers.any(Employee.class)))
                .thenReturn(created);

        String requestBody =
                """
            {
                "firstName": "Jake",
                "lastName": "Brown",
                "fullName": "Jake Brown",
                "salary": 100000,
                "age": 48,
                "jobTitle": "HR",
                "email": "jbrown@reliaquest.com",
                "contractHireDate": "2025-10-24T09:00:00Z"
            }
        """;

        mockMvc.perform(post("/api/v1/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("jbrown@reliaquest.com"));
    }
}
