import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Budget budget = new Budget();

        ArrayList<String> itemNames = new ArrayList<String>();
        ArrayList<String> itemCategories = new ArrayList<String>();
        ArrayList<Double> itemAmounts = new ArrayList<Double>();
        ArrayList<String> categories = new ArrayList<String>();
        ArrayList<Double> categoryTotals = new ArrayList<Double>();

        JFrame frame = new JFrame("Budget Tracker");
        frame.setSize(780, 520);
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
        frame.setVisible(true);

    }
}