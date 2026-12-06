import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        Budget budget = new Budget();

        JFrame frame = new JFrame("Budget Tracker");
        frame.setSize(400, 550);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel totalLabel = new JLabel("Total Budget:");
        totalLabel.setBounds(20, 20, 100, 25);
        frame.add(totalLabel);

        JTextField totalField = new JTextField();
        totalField.setBounds(120, 20, 120, 25);
        frame.add(totalField);

        JButton setBtn = new JButton("Set");
        setBtn.setBounds(250, 20, 80, 25);
        frame.add(setBtn);

        JLabel nameLabel = new JLabel("Item Name:");
        nameLabel.setBounds(20, 60, 100, 25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(120, 60, 150, 25);
        frame.add(nameField);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(20, 95, 100, 25);
        frame.add(amountLabel);

        JTextField amountField = new JTextField();
        amountField.setBounds(120, 95, 150, 25);
        frame.add(amountField);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(20, 130, 100, 25);
        frame.add(categoryLabel);

        JTextField categoryField = new JTextField();
        categoryField.setBounds(120, 130, 150, 25);
        frame.add(categoryField);

        JButton addBtn = new JButton("Add Expense");
        addBtn.setBounds(20, 170, 130, 30);
        frame.add(addBtn);

        JButton removeBtn = new JButton("Remove Item");
        removeBtn.setBounds(160, 170, 130, 30);
        frame.add(removeBtn);

        JTextArea summaryArea = new JTextArea();
        summaryArea.setBounds(20, 215, 360, 240);
        frame.add(summaryArea);

        JLabel warningLabel = new JLabel("");
        warningLabel.setBounds(20, 460, 400, 25);
        warningLabel.setForeground(Color.RED);
        frame.add(warningLabel);

        summaryArea.setText(budget.printSummary());

        setBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double total = Double.parseDouble(totalField.getText());
                budget.setTotalBudget(total);
                if (budget.getRemainingBudget() < 0) {
                    warningLabel.setText("Warning: You have exceeded your budget!");
                } else {
                    warningLabel.setText("");
                }
                summaryArea.setText(budget.printSummary());
            }
        });

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String item = nameField.getText();
                String category = categoryField.getText();
                double amount = Double.parseDouble(amountField.getText());

                budget.add(item, amount, category);

                if (budget.getRemainingBudget() < 0) {
                    warningLabel.setText("Warning: You have exceeded your budget!");
                } else {
                    warningLabel.setText("");
                }

                summaryArea.setText(budget.printSummary());

                nameField.setText("");
                amountField.setText("");
                categoryField.setText("");
            }
        });

        removeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String item = nameField.getText();
                budget.remove(item);

                if (budget.getRemainingBudget() < 0) {
                    warningLabel.setText("Warning: You have exceeded your budget!");
                } else {
                    warningLabel.setText("");
                }

                summaryArea.setText(budget.printSummary());
                nameField.setText("");
            }
        });

        frame.setVisible(true);
    }
}
