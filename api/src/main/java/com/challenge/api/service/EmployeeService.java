package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import java.util.List;
import java.util.UUID;

/**
 * Service layer contract for employee operations.
 */
public interface EmployeeService {

    /**
     * Retrieves all employees.
     *
     * @return list of all employees
     */
    List<Employee> getAllEmployees();

    /**
     * Retrieves a single employee by their unique identifier.
     *
     * @param uuid the employee's UUID
     * @return the matching employee
     * @throws org.springframework.web.server.ResponseStatusException if no employee is found
     */
    Employee getEmployeeByUuid(UUID uuid);

    /**
     * Creates a new employee from the supplied request data.
     *
     * @param request the employee creation payload
     * @return the newly created employee
     */
    Employee createEmployee(CreateEmployeeRequest request);
}
