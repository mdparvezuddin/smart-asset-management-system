# 🖥️ Smart Asset Management System (SAMS)

A comprehensive **Enterprise Asset Management System** developed using **Spring Boot**, **Spring Security**, **Thymeleaf**, and **PostgreSQL**.

This application helps organizations manage company assets, employees, departments, vendors, maintenance requests, damage reports, and asset assignments through a secure role-based web interface.

---

# 🚀 Project Overview

The Smart Asset Management System (SAMS) is designed to simplify the complete lifecycle of organizational assets.

The application provides administrators with a centralized dashboard to manage:

- Departments
- Employees
- Asset Categories
- Vendors
- Assets
- Asset Assignments
- Maintenance Requests
- Damage Reports

It also implements authentication, authorization, validation, and business rules similar to enterprise-level applications.

---

# ✨ Features

## Authentication & Security

- Spring Security Integration
- Database Authentication
- BCrypt Password Encryption
- Role-Based Authorization
- Custom Login Page
- Access Denied Page
- Session-Based Authentication

### Roles

#### 👨‍💼 ADMIN

Has complete access to:

- Dashboard
- Departments
- Employees
- Categories
- Vendors
- Assets
- Asset Assignments
- Maintenance
- Damage Reports

#### 👨‍💻 EMPLOYEE

Has access to:

- Employee Dashboard
- Personal Asset Information (foundation implemented)

---

# 📦 Modules

## Dashboard

- Live statistics
- Total Departments
- Total Employees
- Total Vendors
- Total Assets
- Available Assets
- Assigned Assets
- Assets Under Maintenance
- Damaged Assets
- Maintenance Requests
- Damage Reports
- Quick Action Buttons
- Chart.js Dashboard Analytics

---

## Department Management

- Add Department
- Update Department
- Delete Department
- View Departments
- Input Validation

---

## Employee Management

- Add Employee
- Update Employee
- Delete Employee
- Department Mapping
- Employee Code Validation
- Email Validation
- Phone Validation
- Joining Date Validation

---

## Vendor Management

- Vendor Registration
- Vendor Update
- Vendor Deletion
- Email Validation
- Phone Validation
- Duplicate Vendor Prevention

---

## Asset Category Management

- Add Category
- Update Category
- Delete Category
- Duplicate Category Validation

---

## Asset Management

Manage complete inventory including:

- Asset Code
- Asset Name
- Serial Number
- Brand
- Model
- Purchase Date
- Purchase Cost
- Warranty Expiry
- Vendor Mapping
- Category Mapping
- Asset Status
- Condition Status

---

## Asset Assignment

Assign company assets to employees.

Supports:

- Asset Assignment
- Asset Return
- Assignment Status Tracking

Business Rule:

- Only AVAILABLE assets can be assigned.

---

## Maintenance Module

Track maintenance lifecycle.

Supports:

- Create Maintenance Request
- Complete Maintenance
- Vendor Mapping
- Maintenance Status

Business Rules:

- Assigned assets cannot be sent for maintenance.
- Assets already under maintenance cannot be maintained again.

---

## Damage Report Module

Employees can report damaged assets.

Supports:

- Damage Reporting
- Resolve Damage
- Admin Remarks
- Damage Status Tracking

Business Rules:

- Prevent duplicate damage reports
- Resolve damaged assets

---

# 🔒 Security Features

- Spring Security
- Role-Based Authorization
- BCrypt Password Encoding
- Database Authentication
- Session Management
- Custom Login Page
- Protected URLs
- Access Denied Handling

---

# ✅ Validation

The application uses **Jakarta Bean Validation**.

Examples include:

### Department

- Required Name
- Required Description

### Employee

- Employee Code Required
- Unique Employee Code
- Email Validation
- Phone Validation
- Future Date Prevention

### Vendor

- Email Validation
- Phone Validation
- Duplicate Vendor Prevention

### Asset Category

- Duplicate Category Prevention

### Asset

- Unique Asset Code
- Unique Serial Number
- Purchase Cost Validation
- Purchase Date Validation
- Warranty Validation

---

# ⚙️ Business Rules

The system includes several business validations.

Examples:

- Duplicate vendors are not allowed.
- Duplicate asset categories are not allowed.
- Duplicate employee codes are not allowed.
- Duplicate emails are not allowed.
- Only AVAILABLE assets can be assigned.
- Assigned assets cannot be reassigned.
- Assigned assets cannot be moved directly to maintenance.
- Assets already under maintenance cannot be maintained again.
- Returned assignments cannot be returned twice.

---

# 📊 Dashboard Analytics

The dashboard displays live statistics from PostgreSQL.

- Total Departments
- Total Employees
- Total Categories
- Total Vendors
- Total Assets
- Available Assets
- Assigned Assets
- Assets Under Maintenance
- Damaged Assets
- Total Assignments
- Maintenance Requests
- Damage Reports

---

# 🛠️ Technologies Used

## Backend

- Java 21
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate

## Frontend

- Thymeleaf
- HTML5
- CSS3
- Bootstrap 5
- Bootstrap Icons
- JavaScript
- Chart.js

## Database

- PostgreSQL

## Build Tool

- Maven

## API Documentation

- Swagger / OpenAPI

## IDE

- Spring Tool Suite (STS)

---

# 📁 Project Structure

```text
src
│
├── config
├── controller
├── dto
├── entity
├── exception
├── mapper
├── repository
├── security
├── service
├── serviceimpl
├── webcontroller
│
├── resources
│   ├── static
│   ├── templates
│   └── application.properties
│
└── test
```

---

# 🗄️ Database

PostgreSQL is used for persistent storage.

Major Tables:

- users
- roles
- departments
- employees
- vendors
- asset_categories
- assets
- asset_assignments
- maintenance_requests
- damage_reports

---

# 📌 API Documentation

Swagger UI is available after running the application.

```
http://localhost:9999/swagger-ui/index.html
```

---

# ▶️ Running the Project

### Clone Repository

```bash
git clone https://github.com/mdparvezuddin/smart-asset-management-system.git
```

### Navigate

```bash
cd smart-asset-management-system
```

### Configure PostgreSQL

Update:

```
application.properties
```

with your database credentials.

### Run

```bash
mvn spring-boot:run
```

or

Run as

```
Spring Boot App
```

from STS.

---

# 🔑 Default Login Credentials

## Administrator

```
Username : admin

Password : admin123
```

## Employee

```
Username : employee

Password : employee123
```

---

# 🎯 Learning Outcomes

This project demonstrates understanding of:

- Layered Architecture
- MVC Design Pattern
- Spring Security
- Authentication
- Authorization
- Spring Data JPA
- Hibernate ORM
- Entity Relationships
- CRUD Operations
- Bean Validation
- Exception Handling
- Business Rule Implementation
- Dashboard Analytics
- Thymeleaf Templating
- PostgreSQL Integration
- REST APIs
- Swagger Documentation

---

# 🚀 Future Enhancements

The following features are planned:

- Search
- Pagination
- Sorting
- Filtering
- Audit Logging
- File Upload
- QR Code Generation
- Email Notifications
- Excel Export
- PDF Reports
- Docker Support
- Unit Testing
- Integration Testing
- CI/CD Pipeline
- Cloud Deployment

---

# 👨‍💻 Author

**Md Parvezuddin**

Java Full Stack Developer


