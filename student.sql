CREATE DATABASE student_db;
USE student_db;

CREATE TABLE students(
student_id INT PRIMARY KEY AUTO_INCREMENT,
student_name VARCHAR(100),
email VARCHAR(100) UNIQUE,
department VARCHAR(50),
age INT,
marks DECIMAL(5,2)
);

INSERT INTO students(student_name,email,department,age,marks)
VALUES
('Gowri','gowri@gmail.com','CSE',19,85.50),
('Ramesh','ramesh@gmail.com','ECE',20,78.50),
('Suresh','suresh@gmail.com','CSE',21,90.00),
('Kiran','kiran@gmail.com','IT',19,75.50),
('Arun','arun@gmail.com','EEE',20,82.00),
('Priya','priya@gmail.com','CSE',19,95.00),
('Ravi','ravi@gmail.com','ECE',21,88.50),
('Kavya','kavya@gmail.com','IT',20,79.00),
('Manoj','manoj@gmail.com','MECH',22,86.50),
('Divya','divya@gmail.com','CSE',19,92.00);

SELECT * FROM students;