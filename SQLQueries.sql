-- Create the database
CREATE DATABASE IF NOT EXISTS swing_demo;

-- Use the database
USE swing_demo;

-- Create the users table
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL
);
SELECT * FROM users;
DROP TABLE IF EXISTS users;

-- Insert sample users
INSERT INTO users (name, password) VALUES
('john_doe', '123456'),
('alice', 'password123'),
('test_user', 'testpass');

CREATE TABLE IF NOT EXISTS excel (
    id INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100),
    Area VARCHAR(100),
    Address TEXT,
    Phone VARCHAR(20),
    Email VARCHAR(100)
);
DROP TABLE IF EXISTS excel;
SELECT * FROM excel;

INSERT INTO excel (Name, Area, Address, Phone, Email) VALUES
('Happy Minds Tuition', 'Pune', 'Baner Road, Pune', '9876543210', 'happyminds@example.com'),
('Smart Kids Academy', 'Mumbai', 'Andheri East, Mumbai', '9988776655', 'smartkids@example.com'),
('Learn With Fun', 'Pune', 'Kothrud, Pune', '9123456789', 'learnfun@example.com'),
('Bright Future Classes', 'Nashik', 'MG Road, Nashik', '9111222333', 'brightfuture@example.com');

ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY 'root@Pass123';
FLUSH PRIVILEGES;
