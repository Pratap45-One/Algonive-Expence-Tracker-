package gui;

import core.ExpenseManager;
import model.Transaction;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.time.LocalDate;
import java.util.List;

public class ExpenseTrackerGUI {
    private ExpenseManager manager;
    private JFrame frame;
    private DefaultTableModel tableModel;

    public ExpenseTrackerGUI() {
        File data = new File("data/transactions.csv");
        data.getParentFile().mkdirs();
        try { data.createNewFile(); } catch(Exception e){}
        manager = new ExpenseManager(data);
        build();
    }

    private void build() {
        frame = new JFrame("Expense Tracker - GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLayout(new BorderLayout());

        // Top input panel
        JPanel input = new JPanel();
        input.setLayout(new GridLayout(2,5,5,5));
        JTextField typeField = new JTextField("Expense"); // Income or Expense
        JTextField categoryField = new JTextField("Food");
        JTextField amountField = new JTextField();
        JTextField dateField = new JTextField(LocalDate.now().toString());
        JTextField descField = new JTextField();

        input.add(new JLabel("Type")); input.add(new JLabel("Category")); input.add(new JLabel("Amount"));
        input.add(new JLabel("Date (YYYY-MM-DD)")); input.add(new JLabel("Description"));
        input.add(typeField); input.add(categoryField); input.add(amountField); input.add(dateField); input.add(descField);

        frame.add(input, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(new String[] {"Date","Type","Category","Amount","Description"}, 0);
        JTable table = new JTable(tableModel);
        JScrollPane sp = new JScrollPane(table);
        frame.add(sp, BorderLayout.CENTER);

        // Buttons
        JPanel buttons = new JPanel();
        JButton addBtn = new JButton("Add"); 
        JButton refreshBtn = new JButton("Refresh"); 
        JButton summaryBtn = new JButton("Summary");

        buttons.add(addBtn); buttons.add(refreshBtn); buttons.add(summaryBtn);
        frame.add(buttons, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            try {
                String type = typeField.getText();
                String cat = categoryField.getText();
                double amt = Double.parseDouble(amountField.getText());
                LocalDate date = LocalDate.parse(dateField.getText());
                String desc = descField.getText();
                Transaction t = new Transaction(type, cat, amt, date, desc);
                manager.addTransaction(t);
                JOptionPane.showMessageDialog(frame, "Added: " + t.toString());
                refreshTable();
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        refreshBtn.addActionListener(e -> refreshTable());

        summaryBtn.addActionListener(e -> {
            double income = manager.totalIncome();
            double expense = manager.totalExpense();
            StringBuilder sb = new StringBuilder();
            sb.append("Total Income: ").append(income).append("\n");
            sb.append("Total Expense: ").append(expense).append("\n");
            sb.append("Net Balance: ").append(income - expense).append("\n\n");
            sb.append("Category breakdown:\n");
            manager.categoryBreakdown().forEach((k,v) -> sb.append(k).append(" -> ").append(v).append("\n"));
            JOptionPane.showMessageDialog(frame, sb.toString());
        });

        refreshTable();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Transaction> all = manager.getAll();
        for(Transaction t: all) {
            tableModel.addRow(new Object[] { t.getDate().toString(), t.getType(), t.getCategory(), t.getAmount(), t.getDescription() });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpenseTrackerGUI());
    }
}
