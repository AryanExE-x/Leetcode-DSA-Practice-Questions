# Write your MySQL query statement below
select 
    query_name, 
    ROUND(AVG(rating/position),2) as quality,
    ROUND(SUM(rating < 3) * 100.0 / COUNT(*), 2) AS poor_query_percentage
    ##    ROUND(AVG(rating < 3) * 100, 2) AS poor_query_percentage

from queries q
group by query_name;
