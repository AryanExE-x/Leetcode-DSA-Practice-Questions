# Write your MySQL query statement below
select *
FROM Cinema c
WHERE c.id%2!=0 and description!='boring'
ORDER BY rating desc;