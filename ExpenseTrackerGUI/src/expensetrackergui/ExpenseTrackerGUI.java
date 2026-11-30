/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package expensetrackergui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ExpenseTrackerGUI extends JFrame {

    private double balance = 0;
    private double income = 0;
    private double expenses = 0;

    private JLabel balanceLabel;
    private JLabel incomeLabel;
    private JLabel expenseLabel;

    private JTextField descriptionField;
    private JTextField amountField;
    private JComboBox<String> typeBox;
    private JComboBox<String> categoryBox;

    private DefaultTableModel model;
    private JTable table;

    public ExpenseTrackerGUI() {

        setTitle("Personal Expense Tracker");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        main.setBackground(new Color(245, 247, 250));

        JLabel title = new JLabel("Personal Finance Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 25));

        main.add(title, BorderLayout.NORTH);

        // Dashboard cards
        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(new Color(245, 247, 250));

        balanceLabel = new JLabel("R0.00");
        incomeLabel = new JLabel("R0.00");
        expenseLabel = new JLabel("R0.00");

        cards.add(createCard("Available Balance", balanceLabel));
        cards.add(createCard("Total Income", incomeLabel));
        cards.add(createCard("Total Expenses", expenseLabel));

        // Input form
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("New Transaction"));

        descriptionField = new JTextField();
        amountField = new JTextField();

        typeBox = new JComboBox<>(
            new String[]{"Income", "Expense"}
        );

        categoryBox = new JComboBox<>(
            new String[]{
                "Food", "Transport", "Education",
                "Entertainment", "Shopping", "Other"
            }
        );

        JButton addButton = new JButton("Add Transaction");
        JButton deleteButton = new JButton("Delete Selected");

        form.add(new JLabel("Description:"));
        form.add(descriptionField);

        form.add(new JLabel("Amount (R):"));
        form.add(amountField);

        form.add(new JLabel("Transaction Type:"));
        form.add(typeBox);

        form.add(new JLabel("Category:"));
        form.add(categoryBox);

        form.add(addButton);
        form.add(deleteButton);

        // Transaction table
        model = new DefaultTableModel(
            new String[]{
                "Description", "Amount", "Type", "Category"
            }, 0
        );

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(new Color(245, 247, 250));

        center.add(cards, BorderLayout.NORTH);
        center.add(form, BorderLayout.CENTER);
        center.add(scroll, BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);

        add(main);

        addButton.addActionListener(e -> addTransaction());
        deleteButton.addActionListener(e -> deleteTransaction());
    }

    private JPanel createCard(String title, JLabel value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.PLAIN, 14));

        value.setFont(new Font("Arial", Font.BOLD, 22));
        value.setForeground(new Color(35, 100, 180));

        card.add(heading);
        card.add(value);

        return card;
    }

    private void addTransaction() {

        String description = descriptionField.getText().trim();

        if (description.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Enter a description."
            );
            return;
        }

        try {

            double amount = Double.parseDouble(
                amountField.getText()
            );

            if (amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Amount must be greater than zero."
                );
                return;
            }

            String type = typeBox.getSelectedItem().toString();
            String category = categoryBox.getSelectedItem().toString();

            if (type.equals("Income")) {
                income += amount;
                balance += amount;
            } else {
                if (amount > balance) {
                    JOptionPane.showMessageDialog(
                        this, "Insufficient available balance."
                    );
                    return;
                }

                expenses += amount;
                balance -= amount;
            }

            model.addRow(new Object[]{
                description,
                String.format("R%.2f", amount),
                type,
                category
            });

            updateDashboard();

            descriptionField.setText("");
            amountField.setText("");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid amount."
            );
        }
    }

    private void deleteTransaction() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Select a transaction first."
            );
            return;
        }

        double amount = Double.parseDouble(
            model.getValueAt(row, 1).toString().substring(1)
        );

        String type = model.getValueAt(row, 2).toString();

        if (type.equals("Income")) {
            income -= amount;
            balance -= amount;
        } else {
            expenses -= amount;
            balance += amount;
        }

        model.removeRow(row);
        updateDashboard();
    }

    private void updateDashboard() {

        balanceLabel.setText(String.format("R%.2f", balance));
        incomeLabel.setText(String.format("R%.2f", income));
        expenseLabel.setText(String.format("R%.2f", expenses));
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ExpenseTrackerGUI().setVisible(true);
        });
    }
}