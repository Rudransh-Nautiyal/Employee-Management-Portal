package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.modal.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // Custom methods (optional - add if needed later)
    // Optional<Employee> findByEmail(String email);

}
