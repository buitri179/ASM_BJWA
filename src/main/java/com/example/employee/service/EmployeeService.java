package com.example.employee.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.employee.model.Employee;

@Service
public class EmployeeService {

    private Map<Long, Employee> employeeMap = new HashMap<>();

    // GET ALL
    public Collection<Employee> getAllEmployees() {
        return employeeMap.values();
    }

    // GET BY ID
    public Employee getEmployeeById(Long id) {
        return employeeMap.get(id);
    }

    // POST
    public Employee addEmployee(Employee employee) {
        employeeMap.put(employee.getEmployeeId(), employee);
        return employee;
    }

    // PUT
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = employeeMap.get(id);
        if (existing != null) {
            existing.setEmployeeName(employee.getEmployeeName());
            existing.setEmployeeEmail(employee.getEmployeeEmail());
            existing.setLocation(employee.getLocation());
        }
        return existing;
    }

    // DELETE
    public void deleteEmployee(Long id) {
        employeeMap.remove(id);
    }
}