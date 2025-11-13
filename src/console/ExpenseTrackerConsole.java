package console;

import core.ExpenseManager;
import model.Transaction;
import java.time.LocalDate;
import java.io.File;
import java.util.List;
import java.util.Scanner;

public class ExpenseTrackerConsole {
    public static void main(String[] args) {
        File data = new File("data/transactions.csv");
        data.getParentFile().mkdirs();
        try { data.createNewFile(); } catch(Exception e){}
        ExpenseManager manager = new ExpenseManager(data);
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        while(choice != 5) {
            System.out.println("\n==== Expense Tracker (Console) ====");
            System.out.println("1. Add Transaction");
            System.out.println("2. View Transactions");
            System.out.println("3. Summary (Income/Expense/Net)"); 
            System.out.println("4. Category Breakdown");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            try { choice = Integer.parseInt(sc.nextLine()); } catch(Exception e){ choice = -1; }
            switch(choice) {
                case 1 -> {
                    System.out.print("Type (Income/Expense): ");
                    String type = sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Amount: ");
                    double amt = 0;
                    try { amt = Double.parseDouble(sc.nextLine()); } catch(Exception e){ System.out.println("Invalid amount"); continue; }
                    System.out.print("Date (YYYY-MM-DD) leave empty for today: ");
                    String d = sc.nextLine();
                    LocalDate date = d.isBlank() ? LocalDate.now() : LocalDate.parse(d);
                    System.out.print("Description (optional): ");
                    String desc = sc.nextLine();
                    Transaction t = new Transaction(type, cat, amt, date, desc);
                    manager.addTransaction(t);
                    System.out.println("Added: " + t);
                }
                case 2 -> {
                    List<Transaction> all = manager.getAll();
                    System.out.println("Date | Type | Category | Amount | Description");
                    for(Transaction t: all) System.out.println(t);
                }
                case 3 -> {
                    double income = manager.totalIncome();
                    double expense = manager.totalExpense();
                    System.out.println("Total Income: " + income);
                    System.out.println("Total Expense: " + expense);
                    System.out.println("Net Balance: " + (income - expense));
                }
                case 4 -> {
                    System.out.println("Category breakdown (expense positive means expense):");
                    manager.categoryBreakdown().forEach((k,v)-> System.out.println(k + " -> " + v));
                }
                case 5 -> System.out.println("Goodbye!"); 
                default -> System.out.println("Invalid choice."); 
            }
        }
        sc.close();
    }
}
