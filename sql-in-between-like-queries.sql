-- Topic 26: SQL IN, BETWEEN & LIKE Queries

USE campus_db;

-- IN / NOT IN
SELECT full_name, track, city
FROM trainees
WHERE city IN ('Hyderabad', 'Chennai', 'Pune');

SELECT full_name, track
FROM trainees
WHERE track NOT IN ('Cloud & DevOps');

-- BETWEEN (inclusive range)
SELECT full_name, stipend
FROM trainees
WHERE stipend BETWEEN 20000.00 AND 24000.00;

SELECT full_name, joined_on
FROM trainees
WHERE joined_on BETWEEN '2026-01-01' AND '2026-01-31';

-- LIKE pattern matching (% = zero or more chars, _ = single char)
SELECT full_name, track
FROM trainees
WHERE full_name LIKE 'S%';

SELECT full_name, city
FROM trainees
WHERE city LIKE '%bad';

SELECT full_name
FROM trainees
WHERE full_name LIKE '_____ %';
