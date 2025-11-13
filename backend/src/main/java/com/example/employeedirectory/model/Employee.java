package com.example.employeedirectory.model;

import jakarta.persistence.*; // FIXED: Changed javax.persistence to jakarta.persistence
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String department;
    private String email;
    private LocalDate joinDate;

    public Employee() {}

    public Employee(String name, String department, String email, LocalDate joinDate) {
        this.name = name;
        this.department = department;
        this.email = email;
        this.joinDate = joinDate;
    }

    // getters & setters (provided by user)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
}