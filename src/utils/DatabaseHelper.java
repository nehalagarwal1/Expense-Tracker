package utils;

import java.sql.*;
import java.util.ArrayList;

public class DatabaseHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/expense_tracker";
    private static final String USER = "root";
    private static final String PASSWORD = "Khushi@123"; // change if differentew

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Add new expense
    public static void addExpense(String category, double amount, String description, String date) {
        String query = "INSERT INTO expenses (category, amount, description, date) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, category);
            ps.setDouble(2, amount);
            ps.setString(3, description);
            if (date == null || date.trim().isEmpty()) {
                ps.setNull(4, Types.DATE);
            } else {
                ps.setString(4, date);
            }
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete expense by ID
    public static void deleteExpense(int id) {
        String query = "DELETE FROM expenses WHERE id = ?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get all expenses
    public static ArrayList<String> getExpenses() {
        return getFilteredExpenses(null, null, null, null, null);
    }

    // Get filtered expenses
    public static ArrayList<String> getFilteredExpenses(String category, String startDate, String endDate,
                                                       Double minAmount, Double maxAmount) {
        ArrayList<String> list = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM expenses WHERE 1=1");

        if (category != null && !category.isEmpty()) query.append(" AND category = ?");
        if (startDate != null && !startDate.isEmpty()) query.append(" AND date >= ?");
        if (endDate != null && !endDate.isEmpty()) query.append(" AND date <= ?");
        if (minAmount != null) query.append(" AND amount >= ?");
        if (maxAmount != null) query.append(" AND amount <= ?");

        query.append(" ORDER BY date DESC");

        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(query.toString())) {
            int index = 1;
            if (category != null && !category.isEmpty()) ps.setString(index++, category);
            if (startDate != null && !startDate.isEmpty()) ps.setString(index++, startDate);
            if (endDate != null && !endDate.isEmpty()) ps.setString(index++, endDate);
            if (minAmount != null) ps.setDouble(index++, minAmount);
            if (maxAmount != null) ps.setDouble(index++, maxAmount);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String dateStr = rs.getString("date");
                if (rs.wasNull()) {
                    dateStr = "N/A";
                }
                list.add(String.format("%d|%s|%.2f|%s|%s",
                        rs.getInt("id"),
                        rs.getString("category"),
                        rs.getDouble("amount"),
                        rs.getString("description"),
                        dateStr));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Update NULL dates to October 2025
    public static void updateNullDatesToOctober2025() {
        String query = "UPDATE expenses SET date = '2025-10-01' WHERE date IS NULL";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
