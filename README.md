# Personal Finance Tracker

A Java console application that helps users manage their personal finances. This application allows users to track income and expenses, categorize transactions, set budgets, and generate financial reports.

## Features

- Add and remove income and expense transactions
- Categorize transactions (food, entertainment, utilities, etc.)
- Set and manage budgets for different expense categories
- Generate monthly and yearly financial reports
- View budget status and remaining budget for each category
- Persist data using file I/O (CSV format)

## How to Use

1. Compile the Java files:
   ```
   javac src/*.java -d bin
   ```

2. Run the application:
   ```
   java -cp bin Main
   ```

3. Use the console menu to interact with the application:
   - Add transactions (income or expenses)
   - View transactions by category or type
   - Set budgets for expense categories
   - Generate monthly or yearly reports
   - Check budget status

## Project Structure

- `Transaction.java` - Represents a financial transaction (income or expense)
- `Budget.java` - Manages budget allocations for different expense categories
- `FileManager.java` - Handles reading and writing data to files
- `ReportGenerator.java` - Generates financial reports
- `FinanceTracker.java` - Main class that integrates all components
- `FinanceTrackerConsole.java` - Console-based user interface
- `Main.java` - Entry point for the application

## Data Storage

The application stores data in CSV files in the `data` directory:
- `transactions.csv` - Transaction records
- `budgets.csv` - Budget allocations

## Requirements

- Java 8 or higher
