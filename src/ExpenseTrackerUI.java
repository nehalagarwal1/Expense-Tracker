import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.*;
import utils.DatabaseHelper;

public class ExpenseTrackerUI extends JFrame {
    private JTextField categoryField, amountField, descriptionField, dateField;
    private JTextField filterCategoryField, filterStartDateField, filterEndDateField, filterMinAmountField, filterMaxAmountField;
    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel totalLabel;
    private double totalExpense = 0.0;

    public ExpenseTrackerUI() {
        setTitle("Expense Tracker Dashboard");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- HEADER ----------
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185)); // Blue header
        headerPanel.setPreferredSize(new Dimension(900, 60));
        JLabel headerLabel = new JLabel("Expense Tracker Dashboard");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);

        // ---------- INPUT PANEL ----------
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(236, 240, 241)); // Light grey
        inputPanel.setLayout(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Expense"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        categoryField = new JTextField(15);
        amountField = new JTextField(15);
        descriptionField = new JTextField(15);
        dateField = new JTextField(LocalDate.now().toString(), 15);

        JButton addButton = new JButton("➕ Add Expense");
        addButton.setBackground(new Color(52, 152, 219));
        addButton.setForeground(Color.BLACK);
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        addButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JButton viewButton = new JButton("👁️ View Expenses");
        viewButton.setBackground(new Color(46, 204, 113));
        viewButton.setForeground(Color.BLACK);
        viewButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        viewButton.setFocusPainted(false);
        viewButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        viewButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JButton deleteButton = new JButton("🗑️ Delete Expense");
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.BLACK);
        deleteButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        deleteButton.setFocusPainted(false);
        deleteButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        deleteButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Add components using GridBagLayout
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(categoryField, gbc);
        gbc.gridx = 2;
        inputPanel.add(new JLabel("Amount:"), gbc);
        gbc.gridx = 3;
        inputPanel.add(amountField, gbc);
        gbc.gridx = 4;
        inputPanel.add(addButton, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(descriptionField, gbc);
        gbc.gridx = 2;
        inputPanel.add(new JLabel("Date:"), gbc);
        gbc.gridx = 3;
        inputPanel.add(dateField, gbc);
        gbc.gridx = 4;
        inputPanel.add(viewButton, gbc);

        gbc.gridx = 4; gbc.gridy = 2;
        inputPanel.add(deleteButton, gbc);

        add(inputPanel, BorderLayout.NORTH);

        // ---------- TABLE ----------
        String[] columns = {"ID", "Category", "Amount (₹)", "Description", "Date"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);

        // Alternate row colours
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : Color.WHITE);
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ---------- FILTER PANEL ----------
        JPanel filterPanel = new JPanel();
        filterPanel.setBackground(new Color(236, 240, 241)); // Light grey
        filterPanel.setLayout(new GridBagLayout());
        filterPanel.setBorder(BorderFactory.createTitledBorder("Filter Expenses"));
        GridBagConstraints fgbc = new GridBagConstraints();
        fgbc.insets = new Insets(5, 5, 5, 5);

        filterCategoryField = new JTextField(10);
        filterStartDateField = new JTextField(10);
        filterEndDateField = new JTextField(10);
        filterMinAmountField = new JTextField(10);
        filterMaxAmountField = new JTextField(10);

        JButton filterButton = new JButton("🔍 Filter");
        filterButton.setBackground(new Color(155, 89, 182));
        filterButton.setForeground(Color.BLACK);
        filterButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        filterButton.setFocusPainted(false);
        filterButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        filterButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        fgbc.gridx = 0; fgbc.gridy = 0;
        filterPanel.add(new JLabel("Category:"), fgbc);
        fgbc.gridx = 1;
        filterPanel.add(filterCategoryField, fgbc);
        fgbc.gridx = 2;
        filterPanel.add(new JLabel("Start Date:"), fgbc);
        fgbc.gridx = 3;
        filterPanel.add(filterStartDateField, fgbc);
        fgbc.gridx = 4;
        filterPanel.add(new JLabel("End Date:"), fgbc);
        fgbc.gridx = 5;
        filterPanel.add(filterEndDateField, fgbc);

        fgbc.gridx = 0; fgbc.gridy = 1;
        filterPanel.add(new JLabel("Min Amount:"), fgbc);
        fgbc.gridx = 1;
        filterPanel.add(filterMinAmountField, fgbc);
        fgbc.gridx = 2;
        filterPanel.add(new JLabel("Max Amount:"), fgbc);
        fgbc.gridx = 3;
        filterPanel.add(filterMaxAmountField, fgbc);
        fgbc.gridx = 5;
        filterPanel.add(filterButton, fgbc);

        // ---------- SOUTH PANEL (Filter + Footer) ----------
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(filterPanel, BorderLayout.CENTER);

        // ---------- FOOTER ----------
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setBackground(new Color(44, 62, 80)); // Dark grey-blue

        totalLabel = new JLabel("Total Expense: ₹0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(Color.WHITE);

        footerPanel.add(totalLabel);
        southPanel.add(footerPanel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);

        // ---------- ACTION ----------
        addButton.addActionListener(e -> addExpense());
        viewButton.addActionListener(e -> loadExpenses());
        deleteButton.addActionListener(e -> deleteExpense());
        filterButton.addActionListener(e -> filterExpenses());

        // Load expenses on startup
        loadExpenses();
    }

    private void addExpense() {
        String category = categoryField.getText();
        String amountText = amountField.getText();
        String description = descriptionField.getText();
        String date = dateField.getText();

        if (category.isEmpty() || amountText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            DatabaseHelper.addExpense(category, amount, description, date);
            loadExpenses(); // Refresh table and total
            categoryField.setText("");
            amountField.setText("");
            descriptionField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadExpenses() {
        tableModel.setRowCount(0); // Clear table
        ArrayList<String> expenses = DatabaseHelper.getExpenses();
        totalExpense = 0.0;
        for (String expense : expenses) {
            String[] parts = expense.split("\\|");
            if (parts.length >= 5) {
                int id = Integer.parseInt(parts[0]);
                String category = parts[1];
                double amount = Double.parseDouble(parts[2]);
                String description = parts[3];
                String date = parts[4];
                Vector<Object> row = new Vector<>();
                row.add(id);
                row.add(category);
                row.add(amount);
                row.add(description);
                row.add(date);
                tableModel.addRow(row);
                totalExpense += amount;
            }
        }
        totalLabel.setText(String.format("Total Expense: ₹%.2f", totalExpense));
    }

    private void deleteExpense() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an expense to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        DatabaseHelper.deleteExpense(id);
        loadExpenses(); // Refresh table and total
    }

    private void filterExpenses() {
        String category = filterCategoryField.getText().trim();
        String startDate = filterStartDateField.getText().trim();
        String endDate = filterEndDateField.getText().trim();
        Double minAmount = null;
        Double maxAmount = null;
        try {
            if (!filterMinAmountField.getText().trim().isEmpty()) {
                minAmount = Double.parseDouble(filterMinAmountField.getText().trim());
            }
            if (!filterMaxAmountField.getText().trim().isEmpty()) {
                maxAmount = Double.parseDouble(filterMaxAmountField.getText().trim());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount in filter!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        tableModel.setRowCount(0); // Clear table
        ArrayList<String> expenses = DatabaseHelper.getFilteredExpenses(
            category.isEmpty() ? null : category,
            startDate.isEmpty() ? null : startDate,
            endDate.isEmpty() ? null : endDate,
            minAmount, maxAmount
        );
        totalExpense = 0.0;
        for (String expense : expenses) {
            String[] parts = expense.split("\\|");
            if (parts.length >= 5) {
                int id = Integer.parseInt(parts[0]);
                String cat = parts[1];
                double amount = Double.parseDouble(parts[2]);
                String description = parts[3];
                String date = parts[4];
                Vector<Object> row = new Vector<>();
                row.add(id);
                row.add(cat);
                row.add(amount);
                row.add(description);
                row.add(date);
                tableModel.addRow(row);
                totalExpense += amount;
            }
        }
        totalLabel.setText(String.format("Total Expense: ₹%.2f", totalExpense));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpenseTrackerUI().setVisible(true));
    }
}
