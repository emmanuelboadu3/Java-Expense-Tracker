import java.time.LocalDate;

/**
 * Expense class represents a single expense record
 * It stores category, amount, and date of the expense.
 */
public class Expense {
    private String category;
    private double amount;
    private LocalDate date;

    // Constructor to initialize an expense
    public Expense(String category, double amount, LocalDate date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    // Getter and setter for category
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Getter and setter for amount
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    // Getter and setter for date
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    // Override toString() to display expense nicely
    @Override
    public String toString() {
        return date + " | " + category + " | $" + amount;
    }
}
