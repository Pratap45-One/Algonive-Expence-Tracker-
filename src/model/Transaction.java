package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String type; // Income or Expense
    private String category;
    private double amount;
    private LocalDate date;
    private String description;

    public Transaction(String type, String category, double amount, LocalDate date, String description) {
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description == null ? "" : description;
    }

    public String getType() { return type; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ISO_LOCAL_DATE;
        return date.format(f) + " | " + type + " | " + category + " | " + amount + " | " + description;
    }

    public String toCSV() {
        DateTimeFormatter f = DateTimeFormatter.ISO_LOCAL_DATE;
        return date.format(f) + "," + type + "," + category + "," + amount + "," + description.replace(',', ' ');
    }

    public static Transaction fromCSV(String line) {
        try {
            String[] parts = line.split(",",5);
            if(parts.length < 5) return null;
            java.time.LocalDate d = java.time.LocalDate.parse(parts[0]);
            String type = parts[1];
            String category = parts[2];
            double amount = Double.parseDouble(parts[3]);
            String desc = parts[4];
            return new Transaction(type, category, amount, d, desc);
        } catch(Exception e) {
            return null;
        }
    }
}
