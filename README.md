Employee Leave Management System

This is a Java Spring Boot–based Leave Management System designed to streamline employee leave requests and approval workflows.
The project supports employee management, leave applications, admin approvals, soft delete functionality, and yearly leave validation.

✨ Features
👨‍💻 Employee Features

Add & update employee details

View active employees

Soft delete employees (active = N)

Fetch employee leave history
📝 Leave Management

Apply for leave

Update leave when status = PENDING

Cancel leave (soft delete → active = N)

Admin can approve/reject leave

Prevent overlapping leave requests

Max 15 continuous days per request

Max 30 leaves per year

Auto-calculate leaves per year

👨‍💼 Admin Panel

View all pending leave requests

Approve/Reject leave requests

View yearly reports

🔧 Technologies Used

Java + Spring Boot

Spring Data JPA / Hibernate

MySQL
Maven

REST APIs

Lombok

SLF4J Logging

📁 Project Structure
employee-leave-management/
│
├── pom.xml                         # Maven build file
├── src/
│   ├── main/
│   │   ├── java/com/example/ems/
│   │   │   ├── controller/         # REST Controllers
│   │   │   ├── service/            # Business Logic
│   │   │   ├── repository/         # JPA Repositories
│   │   │   ├── entity/             # JPA Entities
│   │   │   ├── dto/                # Data Transfer Objects
│   │   │   └── EmployeeLeaveManagementApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql (optional)
│   └── test/                       # Unit tests
│
└── README.md
🚀 Getting Started
Prerequisites

Java JDK 17+

Maven

MySQL

IDE: IntelliJ IDEA / Eclipse / VS Code

🔧 Installation
1️⃣ Clone the repository:
git clone https://github.com/mfatimakhatoon10/employee-leave-management

2️⃣ Import the project into your IDE

Open IntelliJ/Eclipse

Click: File → Open

Select the project folder and open it as a Maven project
3️⃣ Configure the Database

Create a MySQL database:

CREATE DATABASE employee_leave_management;


Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/employee_leave_management
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
