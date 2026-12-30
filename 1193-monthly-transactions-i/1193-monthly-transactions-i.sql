# Write your MySQL query statement below
select
    LEFT(trans_date,7) as month,
    country,
    COUNT(id) as trans_count,
    SUM(state = 'approved') as approved_count,
    SUM(amount) as trans_total_amount,
    SUM(amount*(state = 'approved')) as approved_total_amount


from 
    transactions
group by 
    month,country;