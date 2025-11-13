package com.example.employeedirectory.controller;

import com.example.employeedirectory.dto.EmployeeRequest;
import com.example.employeedirectory.model.Employee;
import com.example.employeedirectory.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid; // FIXED: Changed javax.validation to jakarta.validation
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200") // allow Angular dev server
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    // POST /api/employees (Create) - Returns 201 Created
    @PostMapping
    public ResponseEntity<Employee> create(@Valid @RequestBody EmployeeRequest req) {
        Employee e = new Employee(req.getName(), req.getDepartment(), req.getEmail(), req.getJoinDate());
        Employee saved = service.create(e);
        return ResponseEntity.created(URI.create("/api/employees/" + saved.getId())).body(saved); 
    }

    // GET /api/employees (List All) - Returns 200 OK
    @GetMapping
    public ResponseEntity<List<Employee>> list() {
        return ResponseEntity.ok(service.listAll()); 
    }

    // GET /api/employees/{id} (Get By ID) - Returns 200 OK or 404 Not Found (via handler)
    @GetMapping("/{id}")
    public ResponseEntity<Employee> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id)); 
    }

    // PUT /api/employees/{id} (Update) - Returns 200 OK or 400 Bad Request/404 Not Found
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id, @Valid @RequestBody EmployeeRequest req) {
        Employee updated = new Employee(req.getName(), req.getDepartment(), req.getEmail(), req.getJoinDate());
        Employee saved = service.update(id, updated);
        return ResponseEntity.ok(saved); 
    }

    // DELETE /api/employees/{id} (Delete) - Returns 204 No Content or 404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); 
    }

    // GET /api/employees/search?dept={}&name={} (Search/Filter) - Returns 200 OK
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> search(
            @RequestParam(required = false) String dept,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(service.search(dept, name)); 
    }
}