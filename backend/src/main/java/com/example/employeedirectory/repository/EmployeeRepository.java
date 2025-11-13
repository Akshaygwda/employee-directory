package com.example.employeedirectory.repository;

import com.example.employeedirectory.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository; // Make sure this import is present
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartmentContainingIgnoreCaseAndNameContainingIgnoreCase(String dept, String name);
}