# Write your MySQL query statement below
SELECT name from Employee
WHERE id IN(
    select managerId from Employee
    GROUP BY managerId
    HAVING COUNT(*)>=5
);