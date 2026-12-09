CREATE DATABASE IF NOT EXISTS college;
USE college;

CREATE TABLE IF NOT EXISTS student (
    id INT PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    marks INT NOT NULL
);

INSERT IGNORE INTO student (id, name, marks) VALUES (1, 'Ravi', 85);
