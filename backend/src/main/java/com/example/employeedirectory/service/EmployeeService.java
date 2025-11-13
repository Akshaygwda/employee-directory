package com.example.employeedirectory.service;

import com.example.employeedirectory.model.Employee;
import com.example.employeedirectory.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    // Constructor injection is the modern, preferred way to handle dependencies
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public Employee create(Employee e) { 
        return repo.save(e); 
    }

    public List<Employee> listAll() { 
        return repo.findAll(); 
    }

    public Employee getById(Long id) {
        // Correctly throws NoSuchElementException for a 404 response via the GlobalExceptionHandler
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Employee not found with id " + id));
    }

    public Employee update(Long id, Employee updated) {
        // 1. Check if the entity exists (throws 404 if not)
        Employee existing = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Employee not found with id " + id));
        
        // 2. Apply updates from the request
        existing.setName(updated.getName());
        existing.setDepartment(updated.getDepartment());
        existing.setEmail(updated.getEmail());
        existing.setJoinDate(updated.getJoinDate());
        
        // 3. Save the modified entity
        return repo.save(existing);
    }

    public void delete(Long id) {
        // Explicitly check existence before deleting for proper 404 handling
        if (!repo.existsById(id)) throw new NoSuchElementException("Employee not found with id " + id);
        repo.deleteById(id);
    }

    public List<Employee> search(String dept, String name) {
        // Converts null inputs to empty strings so the JpaRepository method 
        // finds all employees when the parameter is absent. Very clean!
        String deptQ = (dept == null) ? "" : dept;
        String nameQ = (name == null) ? "" : name;
        return repo.findByDepartmentContainingIgnoreCaseAndNameContainingIgnoreCase(deptQ, nameQ);
    }
}