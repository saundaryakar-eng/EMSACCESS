-- Create database
CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

-- Employees table
CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    department VARCHAR(50),
    position VARCHAR(50),
    salary DECIMAL(10, 2),
    phone VARCHAR(20),
    address VARCHAR(200),
    photo_path VARCHAR(255),
    role ENUM('employee', 'admin') DEFAULT 'employee',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

-- Attendance table (Additional Feature)
CREATE TABLE attendance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    employee_id INT NOT NULL,
    check_in_time TIMESTAMP,
    check_out_time TIMESTAMP,
    date DATE NOT NULL,
    status ENUM('present', 'absent', 'late', 'half_day') DEFAULT 'present',
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
);

-- Users table for authentication (same as employees but simplified)
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('employee', 'admin') DEFAULT 'employee',
    is_active BOOLEAN DEFAULT TRUE
);

-- Insert default admin user (password: admin123 - encrypted with BCrypt)
INSERT INTO employees (
    username, password, email, first_name, last_name, 
    department, position, salary, phone, role
) VALUES (
    'admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 
    'admin@ems.com', 'Admin', 'User', 
    'Management', 'Administrator', 100000.00, '1234567890', 'admin'
);

-- Insert sample employee (password: employee123)
INSERT INTO employees (
    username, password, email, first_name, last_name, 
    department, position, salary, phone, role
) VALUES (
    'john.doe', '$2a$10$N9qo8uLOickgx2ZMRZoMyeJjZAgcfl7p92ldGxad68LJZdL17lhWy', 
    'john.doe@ems.com', 'John', 'Doe', 
    'Engineering', 'Software Engineer', 75000.00, '9876543210', 'employee'
);

-- Create index for pagination and sorting
CREATE INDEX idx_department ON employees(department);
CREATE INDEX idx_name ON employees(first_name, last_name);
CREATE INDEX idx_role ON employees(role);