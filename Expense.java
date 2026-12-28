public class Expense {

    private int id;
    private String name;
    private String category;
    private double amount;

    public Expense(int id, String name, String category, double amount) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public void displayExpense() {

        System.out.printf(
            "%-5d %-20s %-15s Rs. %.2f%n",
            id, name, category, amount
        );
    }
}
