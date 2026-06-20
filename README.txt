# Smart Budget Manager

A Java console application for personal expense tracking and budget management.

## Features
- **Add Expenses** - Track spending by category
- **View Expenses** - See all recorded transactions
- **Budget Management** - Set and monitor monthly budgets
- **Data Persistence** - Expenses saved to file between sessions
- **Category Support** - Organize expenses by custom categories

## Technologies
- Java
- File I/O (data persistence)

## How to Run
```bash
javac src/*.java
java -cp src Main
```

## Project Structure
- `Main.java` - Console interface and menu system
- `ExpenseManager.java` - Core business logic
- `Expense.java` - Expense model
- `Budget.java` - Budget tracking
- `Category.java` - Expense categories
- `FileManager.java` - File I/O operations

## Future Enhancements
- Spring Boot REST API
- MySQL database backend
- Web/mobile frontend
