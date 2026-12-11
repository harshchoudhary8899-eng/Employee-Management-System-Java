# Student Management System (Java + MySQL)

A console-based Student Management System developed using Core Java, Object-Oriented Programming (OOP), JDBC and MySQL. It supports basic student record management through CRUD operations.

## Features
- Add a student
- View all students
- Search for a student by ID
- Update student details
- Delete a student
- Input validation for required fields, email and marks
- Prepared statements for database operations
- Try-with-resources for closing JDBC resources

## Technologies
- Java 17
- MySQL
- JDBC
- Maven

## Project structure
```text
Java-Student-Management-System/
├── database/
│   └── student_management.sql
├── src/main/java/com/studentmanagement/
│   ├── DBConnection.java
│   ├── Main.java
│   ├── Student.java
│   └── StudentDAO.java
├── pom.xml
└── README.md
```

## Setup and run

### 1. Install prerequisites
Install JDK 17 or later, MySQL Server and Maven.

### 2. Create the database
Open MySQL Workbench or the MySQL command line and run the script:
`database/student_management.sql`

### 3. Configure database credentials
Open `src/main/java/com/studentmanagement/DBConnection.java` and replace:
- `root` with your MySQL username, if different.
- `YOUR_MYSQL_PASSWORD` with your local MySQL password.

Do not commit real passwords or other secrets to a public repository. For a public/production project, read credentials from environment variables.

### 4. Build and run
From the project root, run:
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.studentmanagement.Main"
```

If your Maven setup does not have the exec plugin configured, add this plugin inside the `build/plugins` section of `pom.xml`:
```xml
<plugin>
    <groupId>org.codehaus.mojo</groupId>
    <artifactId>exec-maven-plugin</artifactId>
    <version>3.3.0</version>
</plugin>
```

Alternatively, run the main class from your Java IDE after Maven has downloaded the MySQL Connector/J dependency.

## Concepts demonstrated
- Classes, objects, constructors and encapsulation
- Separation of concerns using a model class, DAO class and database connection class
- JDBC connections, prepared statements and result sets
- CRUD operations
- Exception handling and input validation

## Important
This repository is a starter project. Configure it with your own MySQL credentials, run it locally, test each menu option and make any improvements you can explain before submitting it as your own work.
