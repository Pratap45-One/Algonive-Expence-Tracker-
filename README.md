# Algonive_Expense_Tracker
Java Expense Tracker project (Console + Swing GUI)

## Contents
- src/ (Java source files)
  - model/Transaction.java
  - core/ExpenseManager.java
  - console/ExpenseTrackerConsole.java
  - gui/ExpenseTrackerGUI.java
- data/transactions.csv  (sample)
- .gitignore
- BUILD_AND_RUN.txt

## Features
- Add income & expenses
- Categorize transactions
- View transaction history (console + GUI)
- Generate simple summaries (total income, expense, net)
- Persist transactions to CSV (`data/transactions.csv`)

## How to compile & run (command line)
1. Compile:
   ```
   javac -d out src/model/Transaction.java src/core/ExpenseManager.java src/console/ExpenseTrackerConsole.java src/gui/ExpenseTrackerGUI.java
   ```
2. Run console app:
   ```
   java -cp out console.ExpenseTrackerConsole
   ```
3. Run GUI app:
   ```
   java -cp out gui.ExpenseTrackerGUI
   ```

## GitHub repository name suggestion
`Algonive_Expense_Tracker`

