CREATE DATABASE expense_tracker;
USE expense_tracker;

CREATE TABLE expenses (
  id INT AUTO_INCREMENT PRIMARY KEY,
  date DATE NOT NULL,
  category VARCHAR(50),
  description VARCHAR(100),
  amount DECIMAL(10,2)
);
