# Write your MySQL query statement below
select st.student_id,st.student_name,sub.subject_name, COUNT(e.student_id) as attended_exams
FROM students st
CROSS JOIN subjects sub
LEFT JOIN examinations e
ON st.student_id=e.student_id and sub.subject_name=e.subject_name
GROUP BY student_id,subject_name
ORDER BY student_id,subject_name;