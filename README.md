# Personal Micro-Expense Tracker

A complete, standalone Command Line Interface (CLI) application built entirely in **Core Java**. 
This project serves as a "Bring Your Own Project" university submission, designed to trace personal expenses, maintain a standard budget, and persist data across different sessions without relying on any external libraries or databases.

## 🌟 Key Features

- **Set a Monthly Budget:** Log a maximum spending limit to calculate budget health.
- **Add New Expenses:** Track purchases with a Description, Amount, Category, and Date.
- **View All Expenses:** Display your full purchase history in cleanly formatted console tables.
- **Expense Summary:** Automatically calculates the total money spent and notifies you if you are under or over your established budget limit.
- **Persistent Data:** Expenses are saved to an `expenses.csv` file automatically, rendering the state of the application durable between system restarts. The budget limit is safely preserved in `budget.txt`.

## 💻 Technical Concepts Demonstrated

This project adheres strictly to **Object-Oriented Programming (OOP)** foundations and standard **Java best practices**:

1. **Encapsulation (The Model):** Custom `Expense` object instances wrap properties in private fields, protecting data integrity with accessible getters and setters.
2. **Single Responsibility Principle:** `ExpenseTracker` manages application business logic and File I/O, ensuring the `Main` class functions exclusively as the User Interface (UI).
3. **Core File I/O Streams:** Employs standard Java library streams (`FileReader`, `FileWriter`, `BufferedReader`, `PrintWriter`) using *Try-With-Resources* block layouts that prevent OS memory leaks.
4. **Resilient Exception Handling:** The Command Loop expects unpredictability. Utilizing standard `InputMismatchException` `try-catch` blocks, the CLI protects against invalid user types (e.g. entering alphabetical characters instead of digits for currency).

## 🗂 Project Structure

* `Expense.java`: Core model representing the entity of a singular expense.
* `ExpenseTracker.java`: Main logic handler for calculating totals and executing read/write behaviors on CSV.
* `Main.java`: The interactive console application wrapper. Contains the central user loop and main menu scanner logic.

## 🚀 How to Run

### Prerequisites
You need the **Java Development Kit (JDK) 8 or higher** installed on your system. 
Verify installation by opening a command prompt / terminal and entering `javac -version`.

### Execution Steps
1. Navigate your terminal to the project directory containing the source code.
```console
cd e:\JAVA\Project\ExpenseTracker\
```

2. Compile all java files in the directory simultaneously.
```console
javac *.java
```

3. Run the compiled `Main` class to boot the CLI.
```console
java Main
```

## 📝 License
Created for University Academic Purposes as an independent standalone project.
