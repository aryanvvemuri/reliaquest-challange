package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeEntity;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * In-memory implementation of {@link EmployeeService}.
 * Pre-seeded with mock data for demonstration purposes.
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final Map<UUID, EmployeeEntity> employeeStore = new LinkedHashMap<>();

    /** Initializes the store with a small set of mock employees. */
    public EmployeeServiceImpl() {
        seedMockData();
    }

    @Override
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeStore.values());
    }

    @Override
    public Employee getEmployeeByUuid(UUID uuid) {
        EmployeeEntity employee = employeeStore.get(uuid);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with UUID: " + uuid);
        }
        return employee;
    }

    @Override
    public Employee createEmployee(CreateEmployeeRequest request) {
        EmployeeEntity employee = new EmployeeEntity();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(request.getFirstName() + " " + request.getLastName());
        employee.setSalary(request.getSalary());
        employee.setAge(request.getAge());
        employee.setJobTitle(request.getJobTitle());
        employee.setEmail(request.getEmail());
        employee.setContractHireDate(Instant.now());
        employee.setContractTerminationDate(null);

        employeeStore.put(employee.getUuid(), employee);
        return employee;
    }

    private void seedMockData() {
        addMockEmployee("Alice", "Smith", 95000, 32, "Senior Engineer", "alice.smith@company.com");
        addMockEmployee("Bob", "Johnson", 78000, 28, "Software Engineer", "bob.johnson@company.com");
        addMockEmployee("Carol", "Williams", 110000, 40, "Engineering Manager", "carol.williams@company.com");
    }

    private void addMockEmployee(
            String firstName, String lastName, int salary, int age, String jobTitle, String email) {
        EmployeeEntity employee = new EmployeeEntity();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setFullName(firstName + " " + lastName);
        employee.setSalary(salary);
        employee.setAge(age);
        employee.setJobTitle(jobTitle);
        employee.setEmail(email);
        employee.setContractHireDate(Instant.parse("2023-01-15T09:00:00Z"));
        employee.setContractTerminationDate(null);

        employeeStore.put(employee.getUuid(), employee);
    }
}
