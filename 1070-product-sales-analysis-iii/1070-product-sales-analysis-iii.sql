# Write your MySQL query statement below
SELECT product_id, year AS first_year, quantity, price
FROM sales as A
WHERE (product_id,year) 
    IN(
        SELECT product_id, MIN(year) 
        FROM sales as S
        GROUP BY product_id
    );