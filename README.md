# Student Expense Tracker

## Project Overview

The **Student Expense Tracker** is a console-based Java application developed to help students manage and monitor their monthly expenses. It allows users to set a monthly budget, record daily expenses, view spending details, search expenses, and calculate total expenditure.

The application uses Java for programming and MySQL for storing expense details permanently. JDBC is used to establish the connection between Java and the MySQL database.

## Objectives

- To help students manage their monthly budget.
- To record and maintain daily expenses.
- To calculate total expenses and remaining budget.
- To organize expenses based on categories.
- To provide permanent storage of expense records using MySQL.

## Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** Visual Studio Code
- **Server Environment:** XAMPP
- **JDK:** Java 21

## Features

1. **Set Monthly Budget** – Set and save a monthly spending limit.
2. **Add Expense** – Enter expense name, category, and amount.
3. **View Expenses** – Display all recorded expenses.
4. **Search Expense** – Search expenses based on category.
5. **Calculate Total Expenses** – Calculate the total recorded expenditure.
6. **Check Budget** – Compare expenses with the available budget.
7. **Expense Summary** – Display an overview of spending.
8. **Update Budget** – Modify the existing monthly budget.
9. **Delete Expense** – Remove an expense record.

## Project Structure

```text
StudentExpenseTracker/
│
├── src/
│   ├── Main.java
│   ├── Expense.java
│   ├── ExpenseManager.java
│   └── DBConnection.java
│
├── lib/
│   └── mysql-connector-j-26.7.0/
│       └── mysql-connector-j-26.7.0.jar
│
├── out/
│
└── README.md
```

## Database Setup

1. Open XAMPP Control Panel.
2. Start MySQL.
3. Open phpMyAdmin.
4. Create a database named `student_expense_tracker`.
5. Execute the following SQL commands:

```sql
CREATE DATABASE student_expense_tracker;

USE student_expense_tracker;

CREATE TABLE budget (
    id INT PRIMARY KEY,
    monthly_amount DECIMAL(10,2) NOT NULL
);

CREATE TABLE expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    expense_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Installation and Execution

### Prerequisites

- Java Development Kit (JDK 21)
- XAMPP with MySQL
- Visual Studio Code
- MySQL Connector/J

### Step 1: Open the Project

Open the project folder in Visual Studio Code.

### Step 2: Start MySQL

Open XAMPP Control Panel and start the MySQL service.

### Step 3: Compile the Java Files

Open the terminal in the project directory and execute:

```powershell
javac -cp "lib\mysql-connector-j-26.7.0\mysql-connector-j-26.7.0.jar" -d out src\*.java
```

### Step 4: Run the Application

```powershell
java -cp "out;lib\mysql-connector-j-26.7.0\mysql-connector-j-26.7.0.jar" Main
```

## Concepts Implemented

- Classes and Objects
- Variables and Data Types
- Operators
- Conditional Statements
- Loops
- Arrays
- Strings
- Methods
- Exception Handling
- Input Validation
- JDBC Connectivity
- MySQL Database Operations

## Future Enhancements

- Develop a graphical user interface.
- Generate monthly expense reports.
- Add expense charts and visualizations.
- Implement user login and authentication.
- Export expense reports as PDF files.

## Conclusion

The Student Expense Tracker provides a simple and practical way for students to manage their monthly expenses. This project demonstrates the application of Core Java programming concepts, problem-solving techniques, and database connectivity using JDBC and MySQL.

---

**Project Name:** Student Expense Tracker  
**Domain:** Java Programming and Problem Solving  
**Developed Using:** Java, JDBC and MySQL