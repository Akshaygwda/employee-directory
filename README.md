# Employee Directory

A full-stack Employee Directory application with **Angular frontend** and **Java Spring Boot backend**.  
This repository contains everything needed to run the application locally and understand the project structure.

---

## Project Structure

employee-directory/
├─ frontend/   # Angular application
├─ backend/    # Spring Boot API
└─ README.md   # This file

---

## Features

- List, add, edit, and delete employees
- Search and filter employees
- Responsive UI using Angular Material
- REST API backend using Spring Boot
- H2 in-memory database by default (configurable to MySQL/PostgreSQL)
- Proper validation and error handling

---

## Technologies

- Frontend: Angular, TypeScript, HTML5, SCSS, Angular Material
- Backend: Java, Spring Boot, Maven, JPA/Hibernate, REST APIs
- Database: H2 / MySQL / PostgreSQL
- Version Control: Git & GitHub

---

## Setup Instructions

### Prerequisites

- Node.js & npm
- Angular CLI
- Java 17+
- Maven

---

### Run Backend

cd backend
./mvnw spring-boot:run   # Mac/Linux
mvnw.cmd spring-boot:run # Windows

Backend API Base URL: http://localhost:8080/api/employees

**Employee Entity Fields:**

- id (Long)
- name (String)
- department (String)
- email (String, unique)
- joinDate (LocalDate, format yyyy-MM-dd)

**Sample API Endpoints:**

Method | Endpoint                  | Description
-------|---------------------------|------------------------------
GET    | /api/employees            | List all employees
GET    | /api/employees/{id}       | Get employee by ID
POST   | /api/employees            | Add a new employee (JSON body: name, department, email, joinDate)
PUT    | /api/employees/{id}       | Update employee by ID
DELETE | /api/employees/{id}       | Delete employee by ID

---

### Run Frontend

cd frontend
npm install
ng serve

Open browser at: http://localhost:4200  
Frontend calls backend APIs at http://localhost:8080/api/employees

---

## Database

- Default: H2 in-memory database
- Optional: MySQL/PostgreSQL (configure in backend/src/main/resources/application.properties)

---

## Git Ignore

- Frontend: node_modules/, dist/, .angular/
- Backend: target/, .idea/, .classpath, .project, .settings/
- General: .DS_Store, *.log

---

## How to Run Full Stack

1. Start backend first
2. Start frontend second
3. Open browser at http://localhost:4200

---

## License

This project is licensed under the MIT License.
