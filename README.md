# 💰 Expense Tracker (Java + MySQL + Swing)

A simple yet powerful Expense Tracker built using **Java Swing** and **MySQL (via JDBC)**.  
It allows users to **add, view, delete, filter, and calculate total expenses** through a clean graphical interface.

---

## 🚀 Features

- Add new expenses (Category, Amount, Description, Date)
- View all stored expenses from MySQL
- Filter by Category, Date Range, or Amount Range
- View total expense dynamically
- Simple GUI using Java Swing
- Backend powered by MySQL + JDBC

---

## 🧰 Tech Stack

- **Language:** Java
- **Database:** MySQL
- **GUI Framework:** Swing
- **Libraries:** JDBC Connector

---

## ⚙️ Setup Instructions

1. **Create Database**

   ```sql
   CREATE DATABASE expense_tracker;
   USE expense_tracker;

   CREATE TABLE expenses (
     id INT AUTO_INCREMENT PRIMARY KEY,
     date DATE NOT NULL,
     category VARCHAR(50),
     description VARCHAR(100),
     amount DECIMAL(10,2)
   );
   ```

2. **Connect MySQL**

   Update your username/password in `DatabaseHelper.java`

   ```java
   private static final String USER = "root";
   private static final String PASSWORD = "your_password"; // replace with your MySQL password
   ```

3. **Add JDBC Connector**

   Place `mysql-connector-j-9.4.0.jar` inside `lib/`

   Add it to your classpath

4. **Run**

   Compile and run `ExpenseTrackerUI.java`

   Start tracking your expenses! 🎯

🧑‍💻 Author

    Nehal Agarwal
    Java Developer | CSE Undergraduate
    https://github.com/nehalagarwal1
