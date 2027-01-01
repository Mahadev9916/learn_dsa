CREATE TABLE department (
                            id   INT PRIMARY KEY,
                            name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE employee (
                          id            INT PRIMARY KEY,
                          name          VARCHAR(50) NOT NULL,
                          salary        DECIMAL(10,2) NOT NULL CHECK (salary > 0),
                          department_id INT,
                          FOREIGN KEY (department_id) REFERENCES department(id)
);


-- Group by empoyee by deptartment and calculate avg salary

SELECT d.name AS department, AVG(e.salary) AS avg_salary
FROM department d
         JOIN employee e ON e.department_id = d.id
GROUP BY d.id, d.name;


-- Find IT employees earning more than 50,000:
-- SELECT *
-- FROM employee
-- WHERE department = 'IT'
-- AND salary > 50000;