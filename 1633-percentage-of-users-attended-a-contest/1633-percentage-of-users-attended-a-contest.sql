# Write your MySQL query statement below
select DISTINCT(contest_id), ROUND(COUNT(r.user_id)*100.0/(select count(*) from users),2) as percentage
from users u
join register r
on u.user_id=r.user_id
group by contest_id
order by percentage desc,contest_id asc;