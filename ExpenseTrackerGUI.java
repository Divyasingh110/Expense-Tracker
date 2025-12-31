package com.expense;

import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;

public class ExpenseTrackerGUI {

    static JTextArea displayArea;
    static JLabel totalLabel;
    static double total = 0;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Expense Tracker");
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBounds(50, 30, 100, 25);
        frame.add(titleLabel);

        JTextField titleField = new JTextField();
        titleField.setBounds(150, 30, 150, 25);
        frame.add(titleField);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(50, 70, 100, 25);
        frame.add(amountLabel);

        JTextField amountField = new JTextField();
        amountField.setBounds(150, 70, 150, 25);
        frame.add(amountField);

        JButton addButton = new JButton("Add Expense");
        addButton.setBounds(120, 110, 150, 30);
        frame.add(addButton);

        displayArea = new JTextArea();
        displayArea.setBounds(50, 160, 300, 120);
        displayArea.setEditable(false);
        frame.add(displayArea);

        totalLabel = new JLabel("Total Expense: ₹0");
        totalLabel.setBounds(50, 290, 300, 25);
        frame.add(totalLabel);

        addButton.addActionListener(e -> {
            String title = titleField.getText();
            String amountText = amountField.getText();

            if (title.isEmpty() || amountText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter all fields");
            } else {
                try {
                    double amount = Double.parseDouble(amountText);
                    total += amount;

                    displayArea.append("Title: " + title + " | Amount: ₹" + amount + "\n");
                    totalLabel.setText("Total Expense: ₹" + total);

                    saveToFile(title, amount);

                    titleField.setText("");
                    amountField.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid amount");
                }
            }
        });

        frame.setVisible(true);
    }

    static void saveToFile(String title, double amount) {
        try {
            FileWriter writer = new FileWriter("expenses.txt", true);
            writer.write(title + " - ₹" + amount + "\n");
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
