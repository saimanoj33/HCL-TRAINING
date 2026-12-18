-- Topic 20: RDBMS Tables, Constraints, and Keys

CREATE DATABASE IF NOT EXISTS training_db;
USE training_db;

-- Primary Key, NOT NULL, UNIQUE, CHECK, and DEFAULT constraints
CREATE TABLE departments (
    dept_id   INT PRIMARY KEY AUTO_INCREMENT,
    dept_code VARCHAR(10) NOT NULL UNIQUE,
    dept_name VARCHAR(100) NOT NULL
);

CREATE TABLE employees (
    emp_id    INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email     VARCHAR(120) NOT NULL UNIQUE,
    salary    DECIMAL(10, 2) NOT NULL CHECK (salary > 0),
    status    VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    dept_id   INT NOT NULL,
    CONSTRAINT fk_emp_dept FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

-- Composite Primary Key example (junction table)
CREATE TABLE project_assignments (
    emp_id      INT NOT NULL,
    project_id  INT NOT NULL,
    assigned_on DATE NOT NULL,
    PRIMARY KEY (emp_id, project_id),
    CONSTRAINT fk_pa_emp FOREIGN KEY (emp_id) REFERENCES employees(emp_id)
);
