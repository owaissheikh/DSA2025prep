SELECT * from employee
SELECT * from department
SELECT * from manager
SELECT * from project


SELECT  e.employee_name, d.department_name, m.manager_name
from employee e
inner join department d on e.department_id = d.department_id 
inner join manager m on e.manager_id = m.manager_id


SELECT e.employee_name, d.department_name
from employee e 
RIGHT JOIN  department d on e.department_id = d.department_id;



SELECT e.employee_name, d.department_name
from employee e 
LEFT JOIN  department d on e.department_id = d.department_id;

SELECT e.employee_name , d.department_name, m.manager_name, p.project_name
from employee e
LEFT JOIN department d on e.department_id = d.department_id
LEFT JOIN manager m on e.manager_id = m.manager_id
LEFT JOIN project p on e.project_id = p.project_id


SELECT e.employee_name, d.department_name
from employee e 
LEFT JOIN  department d on e.department_id = d.department_id;

