CREATE DATABASE student_management;

USE student_management;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    roll_number VARCHAR(20),
    department VARCHAR(50),
    marks INT,
    attendance INT
);