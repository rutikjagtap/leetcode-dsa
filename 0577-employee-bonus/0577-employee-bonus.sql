# Write your MySQL query statement below
SELECT e.name,b.bonus
FROM Employee As e
LEFT JOIN Bonus As b
ON e.empId = b.empId
WHERE b.bonus <1000 or b.bonus IS NULL