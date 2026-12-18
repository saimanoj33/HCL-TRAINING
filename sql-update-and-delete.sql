-- Topic 24: SQL UPDATE & DELETE (with Transaction Safety)

USE campus_db;

-- Conditional UPDATE
UPDATE trainees
SET stipend = stipend + 2500.00
WHERE track = 'Java Full Stack' AND stipend < 23000.00;

-- Fill missing city for a specific trainee
UPDATE trainees
SET city = 'Hyderabad'
WHERE full_name = 'Vikram Das' AND city IS NULL;

-- Safe DELETE inside a transaction (demonstrating ROLLBACK vs COMMIT)
START TRANSACTION;

DELETE FROM trainees
WHERE trainee_id = 5;

-- Check rows before committing
SELECT * FROM trainees;

-- Undo deletion if unintended, or use COMMIT to persist
ROLLBACK;
