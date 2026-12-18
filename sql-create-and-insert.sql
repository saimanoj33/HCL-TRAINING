-- Topic 23: SQL CREATE & INSERT

CREATE DATABASE IF NOT EXISTS campus_db;
USE campus_db;

CREATE TABLE trainees (
    trainee_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name  VARCHAR(100) NOT NULL,
    track      VARCHAR(50) NOT NULL,
    city       VARCHAR(60),
    stipend    DECIMAL(10, 2) DEFAULT 15000.00,
    joined_on  DATE NOT NULL
);

-- Single-row INSERT
INSERT INTO trainees (full_name, track, city, stipend, joined_on)
VALUES ('Saimanoj Kumar', 'Java Full Stack', 'Hyderabad', 22000.00, '2026-01-15');

-- Multi-row INSERT
INSERT INTO trainees (full_name, track, city, stipend, joined_on)
VALUES
    ('Ananya Rao', 'Java Full Stack', 'Bengaluru', 24000.00, '2026-01-15'),
    ('Karthik Reddy', 'Cloud & DevOps', 'Chennai', 21000.00, '2026-02-01'),
    ('Sneha Iyer', 'Data Engineering', 'Pune', 23500.00, '2026-02-01'),
    ('Vikram Das', 'Java Full Stack', NULL, 18000.00, '2026-02-10');

SELECT * FROM trainees;
