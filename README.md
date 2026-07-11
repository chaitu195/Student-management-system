# Student Management System

A console-based Student Management System built using Java, JDBC, Maven, and MySQL. The application follows a layered architecture and provides complete CRUD operations with input validation and database persistence.

## Features

- Add a new student
- View all students
- Search for a student by ID
- Update student details
- Delete a student with confirmation
- Validate student details and marks
- Handle invalid console input
- Store data persistently in MySQL
- Protect database credentials from Git tracking

## Tech Stack

- Java 21
- JDBC
- MySQL
- Maven
- Git and GitHub

## Project Architecture

```text
App (Presentation Layer)
        |
        v
StudentService (Business Logic & Validation)
        |
        v
StudentDAO (Data Access Layer)
        |
        v
DBConnection (JDBC)
        |
        v
MySQL Database
```

## Project Structure

```text
src/main/java/com/chaitanya/
├── App.java
├── model/
│   └── Student.java
├── dao/
│   └── StudentDAO.java
├── service/
│   └── StudentService.java
└── util/
    └── DBConnection.java
```

## Database Setup

Run the SQL script available at:

```text
database/schema.sql
```

This script creates the `student_management_db` database and the `students` table.

## Configuration

Copy the example configuration file:

```text
src/main/resources/db.properties.example
```

Create a new file named:

```text
src/main/resources/db.properties
```

Add your MySQL configuration:

```properties
db.url=jdbc:mysql://localhost:3306/student_management_db
db.username=root
db.password=your_mysql_password
```

The actual `db.properties` file is excluded from Git to prevent database credentials from being committed.

## Build and Run

Compile the project:

```bash
mvn clean compile
```

Run the application using your IDE with the main class:

```text
com.chaitanya.App
```

## Author

**Chaitanya Krishna Konna**
