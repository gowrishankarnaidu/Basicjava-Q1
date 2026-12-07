CREATE DATABASE company_db;
USE company_db;

CREATE TABLE employees(
employee_id INT PRIMARY KEY AUTO_INCREMENT,
employee_name VARCHAR(100),
designation VARCHAR(50),
department VARCHAR(50),
salary DECIMAL(10,2),
joining_date DATE
);

INSERT INTO employees(employee_name,designation,department,salary,joining_date)
VALUES
('Ramesh','Manager','HR',50000,'2023-01-10'),
('Suresh','Developer','IT',45000,'2022-05-15'),
('Kiran','Tester','IT',35000,'2023-03-20'),
('Arun','Accountant','Finance',40000,'2021-07-12'),
('Priya','Developer','IT',48000,'2022-09-18'),
('Ravi','Designer','Design',38000,'2023-02-25'),
('Kavya','HR Executive','HR',32000,'2021-11-05'),
('Manoj','Analyst','Finance',42000,'2022-04-14'),
('Divya','Team Leader','IT',60000,'2020-08-19'),
('Rahul','Support Engineer','Support',30000,'2023-06-10');

SELECT * FROM employees;