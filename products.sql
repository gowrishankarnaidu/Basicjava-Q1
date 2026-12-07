USE inventory_db;
SELECT * FROM products WHERE price>1000;
SELECT * FROM products WHERE quantity<10;
SELECT * FROM products WHERE category='Electronics' OR category='Furniture';
SELECT * FROM products WHERE product_name LIKE '%Phone%';
SELECT * FROM products WHERE price BETWEEN 500 AND 5000;