# Employee Management System

A production-style backend REST API built with Java and Spring Boot for managing employees, departments, attendance, leaves, salaries, and users.

The application implements JWT-based authentication, role-based authorization, validation, exception handling, API documentation with Swagger/OpenAPI, MySQL persistence, Docker-based deployment, and a live deployment on Render.

## 🚀 Live Demo

**Live API**

https://employee-management-system-b03o.onrender.com

**Swagger / OpenAPI**

https://employee-management-system-b03o.onrender.com/swagger-ui/index.html

> The application is deployed as a Spring Boot REST API and uses MySQL hosted on Aiven.

---

## ✨ Features

* JWT-based authentication
* Secure password hashing using BCrypt
* Role-based authorization
* Owner account initialization
* User management
* Employee management
* Department management
* Attendance management
* Leave management
* Salary management
* Request validation
* Global exception handling
* Standardized API responses
* Swagger/OpenAPI documentation
* MySQL database integration
* Spring Data JPA / Hibernate
* Dockerized application
* GitHub Actions CI
* Cloud deployment using Render
* Cloud MySQL database using Aiven

---

## 🔐 Authentication & Authorization

The application uses **JWT (JSON Web Token)** for stateless authentication.

### Authentication Flow

```text
Register / Login
       ↓
AuthenticationManager
       ↓
User validation
       ↓
JWT generated
       ↓
Client sends JWT with requests
       ↓
JwtAuthenticationFilter
       ↓
Spring Security
       ↓
Role-based endpoint authorization
```

Protected requests require:

```text
Authorization: Bearer <JWT_TOKEN>
```

---

## 👥 Roles

The application supports four roles:

* `OWNER`
* `ADMIN`
* `HR`
* `USER`

### Role Responsibilities

| Module                | USER |  HR | ADMIN | OWNER |
| --------------------- | :--: | :-: | :---: | :---: |
| Authentication        |   ✅  |  ✅  |   ✅   |   ✅   |
| View Employees        |   ✅  |  ✅  |   ✅   |   ✅   |
| Create Employee       |   ❌  |  ✅  |   ✅   |   ✅   |
| Update Employee       |   ❌  |  ✅  |   ✅   |   ✅   |
| Delete Employee       |   ❌  |  ❌  |   ✅   |   ✅   |
| View Attendance       |   ✅  |  ✅  |   ✅   |   ✅   |
| Mark Attendance       |   ❌  |  ✅  |   ✅   |   ✅   |
| Delete Attendance     |   ❌  |  ❌  |   ✅   |   ✅   |
| Department Management |   ❌  |  ✅  |   ✅   |   ✅   |
| Apply Leave           |   ✅  |  ✅  |   ✅   |   ✅   |
| View Leaves           |   ✅  |  ✅  |   ✅   |   ✅   |
| Update Leave Status   |   ❌  |  ✅  |   ✅   |   ✅   |
| View Salary           |   ✅  |  ✅  |   ✅   |   ✅   |
| Create Salary         |   ❌  |  ✅  |   ✅   |   ✅   |
| Update Salary         |   ❌  |  ✅  |   ✅   |   ✅   |
| User Management       |   ❌  |  ❌  |   ❌   |   ✅   |

> `OWNER` is the highest-level application role and is responsible for user/role management.

---

## 📦 Main Modules

### Authentication

* User registration
* User login
* JWT generation
* JWT validation
* BCrypt password encryption

### User Management

* Create users
* Get all users
* Get user by ID
* Update user role
* Delete users

### Employee Management

* Create employees
* Retrieve employees
* Update employee information
* Delete employees

### Department Management

* Create departments
* Retrieve departments
* Update departments
* Delete departments

### Attendance Management

* View attendance
* Mark attendance
* Update attendance
* Delete attendance

### Leave Management

* Apply for leave
* View leave records
* Update leave status

### Salary Management

* View salary information
* Create salary records
* Update salary information

---

## 🛠️ Tech Stack

### Backend

* Java 22
* Spring Boot
* Spring MVC
* Spring Data JPA
* Hibernate
* Spring Security
* JWT

### Database

* MySQL 8
* Aiven MySQL

### Build & Development

* Maven
* Lombok
* IntelliJ IDEA
* Postman

### API Documentation

* Swagger
* OpenAPI

### Deployment & DevOps

* Docker
* Git
* GitHub
* GitHub Actions
* Render
* Aiven

---

## 🏗️ Project Architecture

The project follows a layered architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Security flow:

```text
Request
   ↓
JwtAuthenticationFilter
   ↓
JWT Validation
   ↓
SecurityContext
   ↓
Role Authorization
   ↓
Controller
```

---

## 📁 Project Structure

```text
src/main/java/com/champion/EmsApplication

├── config
│
├── controller
│
├── dto
│   ├── request
│   └── response
│
├── entity
│
├── exception
│
├── mapper
│
├── repository
│
├── security
│
├── service
│   └── impl
│
└── until
```

---

## 🗄️ Database

The application uses **MySQL** with Spring Data JPA and Hibernate.

Production database:

```text
Render
   ↓
Spring Boot Application
   ↓
Aiven MySQL
```

Database configuration is supplied through environment variables rather than hard-coded production credentials.

---

## 🔑 Environment Variables

The application supports environment-based configuration.

Example:

```properties
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
APP_INITIAL_OWNER_USERNAME
APP_INITIAL_OWNER_PASSWORD
```

For local development, configure these values in your local environment.

**Never commit real database passwords, JWT secrets, or production credentials to GitHub.**

---

## 👑 Initial Owner

The application can create an initial `OWNER` account during application startup when the required environment variables are configured.

The application checks whether an OWNER already exists before creating one.

This prevents the OWNER account from being recreated on every application restart.

---

## 📚 API Documentation

Swagger/OpenAPI is available at:

**https://employee-management-system-b03o.onrender.com/swagger-ui/index.html**

The API can be tested directly through Swagger after authentication.

### Example Authentication Request

```http
POST /api/auth/login
```

```json
{
  "username": "jaddu",
  "password": "123456"
}
```

After successful authentication, the API returns a JWT token.

Use the token in Swagger's **Authorize** button:

```text
Bearer <JWT_TOKEN>
```

---

## 🐳 Docker

The application is containerized using Docker.

Build the application:

```bash
./mvnw clean package -DskipTests
```

Build Docker image:

```bash
docker build -t employee-management-system .
```

Run the container:

```bash
docker run -p 8080:8080 employee-management-system
```

---

## 🔄 CI

The project includes a GitHub Actions workflow for continuous integration.

The CI pipeline performs:

```text
Push / Pull Request
        ↓
Checkout source code
        ↓
Set up Java
        ↓
Maven build
        ↓
Docker image build
```

---

## 🚀 Deployment

The application is deployed using Render.

Deployment architecture:

```text
Developer
    ↓
Git
    ↓
GitHub
    ↓
GitHub Actions
    ↓
Docker
    ↓
Render
    ↓
Spring Boot Application
    ↓
Aiven MySQL
```

---

## 🔒 Security

Security-related features include:

* JWT authentication
* Stateless session management
* BCrypt password hashing
* Role-based endpoint authorization
* Protected API endpoints
* Validation of user input
* Centralized exception handling
* Environment-based production configuration

---

## 🧪 Testing

The API can be tested using:

* Swagger UI
* Postman

Example workflow:

```text
Login
  ↓
Receive JWT
  ↓
Authorize Swagger / Postman
  ↓
Call protected endpoints
```

---

## 💻 Run Locally

### 1. Clone the repository

```bash
git clone https://github.com/W1thjawed/employee-management-system.git
```

### 2. Open the project

```bash
cd employee-management-system
```

### 3. Configure MySQL

Create a MySQL database and configure the required datasource environment variables.

### 4. Build the project

```bash
./mvnw clean package -DskipTests
```

On Windows:

```powershell
.\mvnw.cmd clean package -DskipTests
```

### 5. Run the application

```bash
.\mvnw.cmd spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

Swagger locally:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## 📌 API Base URL

### Production

```text
https://employee-management-system-b03o.onrender.com
```

### Local

```text
http://localhost:8080
```

---

## 🎯 Project Goals

This project was built to demonstrate practical backend development skills using the Spring ecosystem, including:

* REST API development
* Layered architecture
* Database persistence
* Authentication and authorization
* JWT security
* Role-based access control
* API validation
* Exception handling
* Dockerization
* CI
* Cloud deployment

---

## 🔮 Future Improvements

Potential future improvements include:

* Automated unit and integration test coverage
* Refresh token mechanism
* Pagination and sorting
* Advanced employee search
* Audit logging
* Email notifications
* API rate limiting
* Production monitoring
* Better observability and metrics

---

## 👨‍💻 Author

**W1thjawed**

GitHub:

https://github.com/W1thjawed

---

## ⭐ Project

If you find this project useful, consider giving the repository a star.
