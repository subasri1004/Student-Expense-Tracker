import java.sql.*;
import java.util.Scanner;

public class ExpenseManager {

    private Expense[] expenses = new Expense[1000];
    private int count = 0;

    private double monthlyBudget;
    private Scanner sc;

    public ExpenseManager(Scanner sc) {
        this.sc = sc;
    }

    // Load monthly budget from database
    public double loadBudget() {

        String sql = "SELECT monthly_amount FROM budget WHERE id = 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                monthlyBudget = rs.getDouble("monthly_amount");
                return monthlyBudget;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        return -1;
    }

    // Set or update monthly budget
    public void setBudget(double amount) {

        String sql = "INSERT INTO budget (id, monthly_amount) VALUES (1, ?) "
                   + "ON DUPLICATE KEY UPDATE monthly_amount = VALUES(monthly_amount)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.executeUpdate();

            monthlyBudget = amount;

            System.out.println("Monthly budget saved successfully!");

        } catch (SQLException e) {
            System.out.println("Unable to save budget: " + e.getMessage());
        }
    }

    // Load expenses from database into array
    private void loadExpenses() {

        count = 0;

        String sql = "SELECT * FROM expenses ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                if (count >= expenses.length) {
                    System.out.println("Expense display limit reached.");
                    break;
                }

                expenses[count] = new Expense(
                    rs.getInt("id"),
                    rs.getString("expense_name"),
                    rs.getString("category"),
                    rs.getDouble("amount")
                );

                count++;
            }

        } catch (SQLException e) {
            System.out.println("Unable to load expenses: " + e.getMessage());
        }
    }

    // Add new expense
    public void addExpense() {

        System.out.print("Enter expense name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Expense name cannot be empty!");
            return;
        }

        System.out.print("Enter category: ");
        String category = sc.nextLine().trim();

        if (category.isEmpty()) {
            System.out.println("Category cannot be empty!");
            return;
        }

        System.out.print("Enter amount: ");
        String input = sc.nextLine().trim();

        double amount;

        try {
            amount = Double.parseDouble(input);

        } catch (NumberFormatException e) {
            System.out.println("Enter a valid amount!");
            return;
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }

        String sql = "INSERT INTO expenses "
                   + "(expense_name, category, amount) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, category);
            ps.setDouble(3, amount);

            ps.executeUpdate();

            loadExpenses();

            System.out.println("Expense added successfully!");
            System.out.println("Expense saved permanently in MySQL.");

        } catch (SQLException e) {
            System.out.println("Unable to add expense: " + e.getMessage());
        }
    }

    // View all expenses
    public void viewExpenses() {

        loadExpenses();

        if (count == 0) {
            System.out.println("No expenses recorded yet!");
            return;
        }

        System.out.println("\n=============== ALL EXPENSES ===============");

        System.out.printf(
            "%-5s %-20s %-15s %s%n",
            "ID", "Name", "Category", "Amount"
        );

        for (int i = 0; i < count; i++) {
            expenses[i].displayExpense();
        }

        System.out.println("============================================");
    }

    // Search expenses by category
    public void searchExpense() {

        loadExpenses();

        System.out.print("Enter category to search: ");
        String category = sc.nextLine().trim();

        if (category.isEmpty()) {
            System.out.println("Category cannot be empty!");
            return;
        }

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (expenses[i].getCategory()
                    .equalsIgnoreCase(category)) {

                if (!found) {
                    System.out.println("\nMatching Expenses:");
                    found = true;
                }

                expenses[i].displayExpense();
            }
        }

        if (!found) {
            System.out.println("No matching expenses found!");
        }
    }

    // Calculate total expenses using array
    public double calculateTotal() {

        loadExpenses();

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += expenses[i].getAmount();
        }

        return total;
    }

    // Option 4: View total expenses
    public void viewTotalExpenses() {

        double total = calculateTotal();

        System.out.println("\n========== TOTAL EXPENSES ==========");
        System.out.println("Number of Expenses: " + count);

        System.out.printf(
            "Total Expenses: Rs. %.2f%n", total
        );

        System.out.println("====================================");
    }

    // Option 5: Check remaining budget
    public void checkBudget() {

        double total = calculateTotal();
        double remaining = monthlyBudget - total;

        System.out.println("\n========== BUDGET DETAILS ==========");

        System.out.printf(
            "Monthly Budget: Rs. %.2f%n", monthlyBudget
        );

        System.out.printf(
            "Total Expenses: Rs. %.2f%n", total
        );

        System.out.printf(
            "Remaining Budget: Rs. %.2f%n", remaining
        );

        if (remaining < 0) {
            System.out.println("Warning! Budget exceeded.");
        } else {
            System.out.println("You are within your budget.");
        }

        System.out.println("====================================");
    }

    // Option 6: Expense summary
    public void expenseSummary() {

        double total = calculateTotal();
        double remaining = monthlyBudget - total;

        System.out.println("\n========== EXPENSE SUMMARY ==========");

        System.out.println("Total Number of Expenses: " + count);

        System.out.printf(
            "Total Spending: Rs. %.2f%n", total
        );

        System.out.printf(
            "Monthly Budget: Rs. %.2f%n", monthlyBudget
        );

        System.out.printf(
            "Remaining Budget: Rs. %.2f%n", remaining
        );

        if (remaining < 0) {
            System.out.println("Budget Status: Exceeded");
        } else {
            System.out.println("Budget Status: Within Budget");
        }

        System.out.println("=====================================");
    }

    // Option 8: Delete an expense
    public void deleteExpense() {

        loadExpenses();

        if (count == 0) {
            System.out.println("No expenses available to delete!");
            return;
        }

        viewExpenses();

        System.out.print("Enter expense ID to delete: ");
        String input = sc.nextLine().trim();

        int id;

        try {
            id = Integer.parseInt(input);

        } catch (NumberFormatException e) {
            System.out.println("Enter a valid expense ID!");
            return;
        }

        String sql = "DELETE FROM expenses WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense deleted successfully!");
                loadExpenses();
            } else {
                System.out.println("Expense ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Unable to delete expense: " + e.getMessage());
        }
    }
}
