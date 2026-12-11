CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL,
    marks DECIMAL(5,2) NOT NULL CHECK (marks >= 0 AND marks <= 100)
);

-- Optional sample record
INSERT INTO students (name, email, course, marks)
VALUES ('Sample Student', 'sample@example.com', 'Computer Science', 85.50);
