CREATE DATABASE companydb;
USE companydb;

CREATE TABLE Employee (
    EmpID INT PRIMARY KEY,
    Name VARCHAR(100),
    Salary DECIMAL(10,2)
);

INSERT INTO Employee VALUES
(101, 'Amit Sharma', 55000),
(102, 'Priya Singh', 60000),
(103, 'Rohan Das', 45000),
(104, 'Neha Verma', 70000);