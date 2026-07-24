CREATE DATABASE IF NOT EXISTS it_complaint_system;

USE it_complaint_system;

CREATE TABLE IF NOT EXISTS complaints (
                                          complaint_id INT AUTO_INCREMENT PRIMARY KEY,
                                          employee_name VARCHAR(100) NOT NULL,
    employee_email VARCHAR(100) NOT NULL,
    issue_type ENUM(
                       'Laptop Issue',
                       'Internet Issue',
                       'Software Issue',
                       'Printer Issue'
                   ) NOT NULL,
    description VARCHAR(500) NOT NULL,
    status ENUM(
                   'Pending',
                   'In Progress',
                   'Resolved'
               ) DEFAULT 'Pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );