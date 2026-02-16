## Java Expense Tracker

# Author: Emmanuel Boadu
# Date: 15/02/2026
# Module #: 3 – Language (Java)

## Description

This project is a Java console-based Expense Tracker.
It allows users to add, edit, delete, view, and search expense records, calculate total spending per category or overall, and persist data to a file so expenses are saved between sessions.

This application is designed to fulfill the Module 3 requirements of CSE 310 – Applied Programming, helping practice Java syntax, object-oriented programming, data structures, methods, loops, conditionals, and file I/O.

# Features

Add expense records with category, amount, and date

Edit existing expense records

Delete expenses

View all expenses with details

Search expenses by category or date

Calculate total spending overall and by category

Input validation and exception handling

Modular methods for maintainability

Interactive console menu

File persistence (save/load expenses from expenses.txt)

# How Requirements Are Met
Requirement	Implementation
User Input & Output	Scanner for input, System.out.println for output, menu-driven interface
Data Storage	ArrayList<Expense> dynamically stores expense objects
Functions / Methods	Modular methods for add, edit, delete, search, calculate totals, save/load data
Control Structures	Loops, if/else statements, switch-case for menu navigation
Error Handling	Input validation and exceptions handled with try/catch
Classes & OOP	Expense class encapsulates category, amount, and date; main program manipulates objects
File I/O	FileWriter and Scanner used to save and load expense data.

# How to Run

Open the project folder in VS Code or IntelliJ IDEA.

Compile the program:

javac Expense.java ExpenseTracker.java


# Run the program:

java ExpenseTracker


Use the menu to add, view, edit, delete, search expenses, or calculate totals.

Video Link:

https://youtu.be/mnl1xe-yHVs

GitHub Link:

https://github.com/emmanuelboadu3/Java-ExpenseTracker