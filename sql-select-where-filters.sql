-- Topic 25: SQL SELECT & WHERE Filters

USE campus_db;

-- Basic projection and alias
SELECT trainee_id AS id, full_name AS name, track, stipend
FROM trainees;

-- Filter with comparison & logical operators
SELECT full_name, city, stipend
FROM trainees
WHERE track = 'Java Full Stack' AND stipend >= 20000.00;

-- OR condition and sorting
SELECT full_name, track, stipend
FROM trainees
WHERE city = 'Hyderabad' OR city = 'Bengaluru'
ORDER BY stipend DESC, full_name ASC;

-- Distinct values and NULL checks
SELECT DISTINCT track FROM trainees;

SELECT full_name
FROM trainees
WHERE city IS NOT NULL
LIMIT 3;
