USE student_db;
SELECT * FROM students WHERE marks>80;
SELECT * FROM students WHERE age BETWEEN 18 AND 22;
SELECT * FROM students WHERE department='CSE';
SELECT * FROM students WHERE marks BETWEEN 60 AND 90;
SELECT * FROM students WHERE student_name LIKE 'A%';