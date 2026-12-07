CREATE DATABASE library_db;
USE library_db;
CREATE TABLE books(
book_id INT PRIMARY KEY AUTO_INCREMENT,
book_name VARCHAR(150),
author VARCHAR(100),
category VARCHAR(50),
price DECIMAL(10,2),
available_copies INT
);
INSERT INTO books(book_name,author,category,price,available_copies) VALUES
('Java Programming','James Gosling','Programming',500,10),
('Python Basics','Guido Van Rossum','Programming',400,15),
('SQL Complete','John Smith','Database',350,8),
('C Programming','Dennis Ritchie','Programming',300,12),
('Data Structures','Mark Allen','Computer Science',600,7),
('Operating System','Galvin','Computer Science',550,9),
('Database System','Korth','Database',700,5),
('Computer Networks','Andrew','Computer Science',450,11),
('Web Development','Jon Duckett','Programming',650,6),
('Artificial Intelligence','Russell','AI',800,4);
SELECT * FROM books;
SELECT * FROM books WHERE category='Programming';