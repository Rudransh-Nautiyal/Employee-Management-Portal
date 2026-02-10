package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.modal.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    // Custom method examples (optional)
    // Department findByDepartmentName(String department_name);

}
