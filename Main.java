import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("        STUDENT EXPENSE TRACKER");
        System.out.println("======================================");

        // Check database connection
        try (Connection con = DBConnection.getConnection()) {

            System.out.println("Database connected successfully!");

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Check XAMPP MySQL and DBConnection.java settings.");

            sc.close();
            return;
        }

        ExpenseManager manager = new ExpenseManager(sc);

        // Load previously saved budget
        double budget = manager.loadBudget();

        if (budget <= 0) {

            System.out.println("\nNo monthly budget found.");

            while (true) {

                System.out.print("Enter your monthly budget: Rs. ");

                String input = sc.nextLine().trim();

                try {
                    budget = Double.parseDouble(input);

                    if (Double.isFinite(budget) && budget > 0) {
                        manager.setBudget(budget);
                        break;
                    }

                    System.out.println("Budget must be greater than zero!");

                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid amount!");
                }
            }

        } else {

            System.out.printf(
                "\nYour saved monthly budget: Rs. %.2f%n", budget
            );
        }

        int choice = 0;

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add New Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Search Expense by Category");
            System.out.println("4. View Total Expenses");
            System.out.println("5. Check Remaining Budget");
            System.out.println("6. View Expense Summary");
            System.out.println("7. Update Monthly Budget");
            System.out.println("8. Delete Expense");
            System.out.println("9. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            String input = sc.nextLine().trim();

            try {
                choice = Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Invalid choice! Enter a number from 1 to 9.");
                continue;
            }

            switch (choice) {

                case 1:
                    manager.addExpense();
                    break;

                case 2:
                    manager.viewExpenses();
                    break;

                case 3:
                    manager.searchExpense();
                    break;

                case 4:
                    manager.viewTotalExpenses();
                    break;

                case 5:
                    manager.checkBudget();
                    break;

                case 6:
                    manager.expenseSummary();
                    break;

                case 7:

                    System.out.print("Enter new monthly budget: Rs. ");

                    String newBudgetInput = sc.nextLine().trim();

                    try {

                        double newBudget =
                            Double.parseDouble(newBudgetInput);

                        if (Double.isFinite(newBudget) && newBudget > 0) {
                            manager.setBudget(newBudget);
                        } else {
                            System.out.println(
                                "Budget must be greater than zero!"
                            );
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid budget!");
                    }

                    break;

                case 8:
                    manager.deleteExpense();
                    break;

                case 9:
                    System.out.println(
                        "Thank you for using Student Expense Tracker!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice! Please select 1 to 9."
                    );
            }

        } while (choice != 9);

        sc.close();
    }
}
