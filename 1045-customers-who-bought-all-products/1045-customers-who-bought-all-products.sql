# Write your MySQL query statement below
select customer_id FROM customer 
GROUP BY customer_id 
HAVING COUNT(DISTINCt product_key)=(SELECT COUNT(product_key) FROM Product);