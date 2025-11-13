package core;

import model.Transaction;
import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class ExpenseManager {
    private List<Transaction> transactions = new ArrayList<>();
    private File storageFile;

    public ExpenseManager(File storageFile) {
        this.storageFile = storageFile;
        loadFromFile();
    }

    public synchronized void addTransaction(Transaction t) {
        transactions.add(t);
        saveToFile();
    }

    public synchronized List<Transaction> getAll() {
        return new ArrayList<>(transactions);
    }

    public double totalIncome() {
        return transactions.stream().filter(t -> t.getType().equalsIgnoreCase("income")).mapToDouble(Transaction::getAmount).sum();
    }

    public double totalExpense() {
        return transactions.stream().filter(t -> t.getType().equalsIgnoreCase("expense")).mapToDouble(Transaction::getAmount).sum();
    }

    public Map<String, Double> categoryBreakdown() {
        return transactions.stream().collect(Collectors.groupingBy(Transaction::getCategory,
            Collectors.summingDouble(t -> t.getType().equalsIgnoreCase("expense") ? t.getAmount() : -t.getAmount())));
    }

    private void loadFromFile() {
        if(storageFile == null) return;
        if(!storageFile.exists()) return;
        try(BufferedReader br = new BufferedReader(new FileReader(storageFile))) {
            String line = br.readLine(); // header
            while((line = br.readLine()) != null) {
                Transaction t = Transaction.fromCSV(line);
                if(t != null) transactions.add(t);
            }
        } catch(Exception e) {
            System.err.println("Failed to load transactions: " + e.getMessage());
        }
    }

    private void saveToFile() {
        if(storageFile == null) return;
        try(PrintWriter pw = new PrintWriter(new FileWriter(storageFile))) {
            pw.println("date,type,category,amount,description");
            for(Transaction t: transactions) pw.println(t.toCSV());
        } catch(Exception e) {
            System.err.println("Failed to save transactions: " + e.getMessage());
        }
    }
}
