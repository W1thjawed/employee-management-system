# Employee Management System

A backend REST API for managing employees, departments, attendance, leaves,
salaries, and users with JWT-based authentication and role-based access control.

## Features

- JWT Authentication
- Role-Based Authorization
- User Management
- Employee Management
- Department Management
- Attendance Management
- Leave Management
- Salary Management
- Input Validation
- Global Exception Handling
- Swagger/OpenAPI Documentation
- MySQL Database
- Dockerized Application
- Docker Compose
- BCrypt Password Encryption

## Roles

The application supports three roles:

- USER
- HR
- ADMIN

### Access Overview

| Module | USER | HR | ADMIN |
|---|---:|---:|---:|
| Authentication | ✅ | ✅ | ✅ |
| View Employees | ✅ | ✅ | ✅ |
| Create Employee | ❌ | ✅ | ✅ |
| Update Employee | ❌ | ✅ | ✅ |
| Delete Employee | ❌ | ❌ | ✅ |
| View Attendance | ✅ | ✅ | ✅ |
| Mark Attendance | ❌ | ✅ | ✅ |
| Delete Attendance | ❌ | ❌ | ✅ |
| Department Management | ❌ | ✅ | ✅ |
| Apply Leave | ✅ | ✅ | ✅ |
| View Leaves | ✅ | ✅ | ✅ |
| Update Leave Status | ❌ | ✅ | ✅ |
| View Salary | ✅ | ✅ | ✅ |
| Create Salary | ❌ | ✅ | ✅ |
| Update Salary Status | ❌ | ✅ | ✅ |
| User Management | ❌ | ❌ | ✅ |

## Tech Stack

- Java 22
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Spring Security
- JWT
- MySQL 8
- Maven
- Lombok
- Swagger / OpenAPI
- Docker
- Docker Compose

## Project Structure

```text
src/main/java/com/champion/EmsApplication

├── config
├── controller
├── dto
│   ├── request
│   └── response
├── entity
├── exception
├── mapper
├── repository
├── security
├── service
│   └── impl
└── until
