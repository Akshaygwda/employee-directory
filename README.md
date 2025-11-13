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

- **Frontend:** Angular, TypeScript, HTML5, SCSS, Angular Material  
- **Backend:** Java, Spring Boot, Maven, JPA/Hibernate, REST APIs  
- **Database:** H2 / MySQL / PostgreSQL  
- **Version Control:** Git & GitHub

---

## Setup Instructions

### Prerequisites

- Node.js & npm
- Angular CLI
- Java 17+
- Maven

---

### Run Backend

```bash
cd backend
./mvnw spring-boot:run   # Mac/Linux
mvnw.cmd spring-boot:run # Windows

Backend API Base URL: http://localhost:8080/api/employees
