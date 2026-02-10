package com.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.modal.Employee;
import com.demo.repository.EmployeeRepository;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // ✅ Constructor Injection (Recommended)
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // ✅ Create / Add Employee
    public Employee addEmployee(Employee e) {
        return employeeRepository.save(e);
    }

    // ✅ Read All Employees
    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // ✅ Read Employee by ID (Optional handled safely)
    @Transactional(readOnly = true)
    public Employee getEmployee(int id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    // ✅ Update Employee (PUT style: full update)
    public Employee updateEmployee(Employee e, int id) {
        Employee existing = getEmployee(id);

        // Full update
        existing.setFirst_name(e.getFirst_name());
        existing.setLast_name(e.getLast_name());
        existing.setEmail(e.getEmail());
        existing.setSalary(e.getSalary());
        existing.setDepartment(e.getDepartment());

        return employeeRepository.save(existing);
    }

    // ✅ Patch Employee (PATCH style: partial update)
    public Employee patchEmployee(Employee e, int id) {
        Employee existing = getEmployee(id);

        // Update only provided (non-null) fields
        if (e.getFirst_name() != null) {
            existing.setFirst_name(e.getFirst_name());
        }

        if (e.getLast_name() != null) {
            existing.setLast_name(e.getLast_name());
        }

        if (e.getEmail() != null) {
            existing.setEmail(e.getEmail());
        }

        if (e.getSalary() != null) {
            existing.setSalary(e.getSalary());
        }

        if (e.getDepartment() != null) {
            existing.setDepartment(e.getDepartment());
        }

        return employeeRepository.save(existing);
    }

    // ✅ Delete Employee by ID (deleteById is correct)
    public void deleteEmployee(int id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

    // ✅ Delete All Employees
    public void deleteAllEmployees() {
        employeeRepository.deleteAll();
    }
}
