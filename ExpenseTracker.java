import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class ExpenseTracker extends JFrame implements ActionListener {
    JTextField dateField, categoryField, amountField, noteField;
    JButton addBtn, deleteBtn, clearBtn;
    JLabel totalLabel;
    JTable table;
    DefaultTableModel model;
    double total = 0.0;

    public ExpenseTracker() {
        setTitle("Personal Expense Tracker");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 5, 5, 5));
        dateField = new JTextField();
        categoryField = new JTextField();
        amountField = new JTextField();
        noteField = new JTextField();
        addBtn = new JButton("Add");
        addBtn.addActionListener(this);

        inputPanel.add(new JLabel("Date"));
        inputPanel.add(new JLabel("Category"));
        inputPanel.add(new JLabel("Amount"));
        inputPanel.add(new JLabel("Note"));
        inputPanel.add(new JLabel(""));
        inputPanel.add(dateField);
        inputPanel.add(categoryField);
        inputPanel.add(amountField);
        inputPanel.add(noteField);
        inputPanel.add(addBtn);

        // Table
        model = new DefaultTableModel(new String[]{"Date", "Category", "Amount", "Note"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Bottom panel
        JPanel bottomPanel = new JPanel();
        deleteBtn = new JButton("Delete Selected");
        deleteBtn.addActionListener(this);
        clearBtn = new JButton("Clear All");
        clearBtn.addActionListener(this);
        totalLabel = new JLabel("Total: ₹0.00");
        bottomPanel.add(deleteBtn);
        bottomPanel.add(clearBtn);
        bottomPanel.add(totalLabel);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            try {
                String date = dateField.getText();
                String cat = categoryField.getText();
                double amt = Double.parseDouble(amountField.getText());
                String note = noteField.getText();

                model.addRow(new Object[]{date, cat, amt, note});
                total += amt;
                totalLabel.setText("Total: ₹" + total);
                dateField.setText("");
                categoryField.setText("");
                amountField.setText("");
                noteField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount or missing fields.");
            }
        } else if (e.getSource() == deleteBtn) {
            int row = table.getSelectedRow();
            if (row >= 0) {
                double amt = Double.parseDouble(model.getValueAt(row, 2).toString());
                total -= amt;
                totalLabel.setText("Total: ₹" + total);
                model.removeRow(row);
            }
        } else if (e.getSource() == clearBtn) {
            model.setRowCount(0);
            total = 0;
            totalLabel.setText("Total: ₹0.00");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ExpenseTracker::new);
    }
}
