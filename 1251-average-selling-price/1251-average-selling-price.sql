# Write your MySQL query statement below
select p.product_id, IFNULL(ROUND((SUM(units*price)/SUM(units)),2),0) AS average_price
FROM prices p
LEFT JOIN UnitsSold u
ON p.product_id=u.product_id 
and u.purchase_date BETWEEN p.start_date and p.end_date
GROUP BY p.product_id;