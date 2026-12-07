CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE patients(
patient_id INT PRIMARY KEY AUTO_INCREMENT,
patient_name VARCHAR(100),
age INT,
gender VARCHAR(20),
disease VARCHAR(100),
doctor_name VARCHAR(100),
admission_date DATE
);

INSERT INTO patients(patient_name,age,gender,disease,doctor_name,admission_date)
VALUES
('Gowri',19,'Male','Fever','Dr.Ramesh','2026-01-10'),
('Ramesh',45,'Male','Diabetes','Dr.Kiran','2026-01-11'),
('Priya',30,'Female','Cold','Dr.Suresh','2026-01-12'),
('Kavya',25,'Female','Headache','Dr.Arjun','2026-01-13'),
('Arun',50,'Male','Blood Pressure','Dr.Ravi','2026-01-14'),
('Divya',35,'Female','Asthma','Dr.Kiran','2026-01-15'),
('Manoj',40,'Male','Heart Problem','Dr.Ramesh','2026-01-16'),
('Rahul',28,'Male','Fever','Dr.Suresh','2026-01-17'),
('Sneha',22,'Female','Migraine','Dr.Arjun','2026-01-18'),
('Suresh',55,'Male','Diabetes','Dr.Ravi','2026-01-19');

SELECT * FROM patients;

SELECT patient_name,disease FROM patients;