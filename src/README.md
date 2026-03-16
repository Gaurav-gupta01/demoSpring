# Student Management System

A Spring Boot REST API for managing student records using a standard 3-layer architecture (Controller-Service-Repository).

## 📁 Project Structure

```text
src/main/java/com/example/demo/
├── controller/
│   └── MainAPi.java          <-- REST Endpoints
├── service/
│   └── StudentService.java    <-- Business Logic
├── repository/
│   └── StudentRepository.java <-- Data Access (JPA)
├── entity/
│   └── Student.java          <-- Database Model
└── dto/
    └── getStudentDetails.java <-- Data Transfer Object