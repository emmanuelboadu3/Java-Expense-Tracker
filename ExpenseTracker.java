import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * ExpenseTracker is the main class that runs the console application.
 * It allows users to add, edit, delete, view, search, calculate, and save/load
 * expenses.
 */
public class ExpenseTracker {
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Expense> expenses = new ArrayList<>();
    private static final String FILE_NAME = "expenses.txt";

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = getIntInput("Choose an option: ");

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> editExpense();
                case 3 -> deleteExpense();
                case 4 -> viewExpenses();
                case 5 -> searchExpenses();
                case 6 -> calculateTotals();
                case 7 -> saveToFile();
                case 8 -> loadFromFile();
                case 0 -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Display the menu options
    private static void showMenu() {
        System.out.println("\n--- Expense Tracker ---");
        System.out.println("1. Add Expense");
        System.out.println("2. Edit Expense");
        System.out.println("3. Delete Expense");
        System.out.println("4. View Expenses");
        System.out.println("5. Search Expenses");
        System.out.println("6. Calculate Totals");
        System.out.println("7. Save to File");
        System.out.println("8. Load from File");
        System.out.println("0. Exit");
    }

    // Add a new expense
    private static void addExpense() {
        try {
            System.out.print("Enter category: ");
            String category = scanner.nextLine();
            double amount = getDoubleInput("Enter amount: ");
            System.out.print("Enter date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(scanner.nextLine());

            expenses.add(new Expense(category, amount, date));
            System.out.println("Expense added successfully!");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    // Edit an existing expense
    private static void editExpense() {
        viewExpenses();
        if (expenses.isEmpty())
            return;

        int index = getIntInput("Enter expense number to edit: ") - 1;
        if (index < 0 || index >= expenses.size()) {
            System.out.println("Invalid expense number.");
            return;
        }

        Expense e = expenses.get(index);

        System.out.print("Enter new category (" + e.getCategory() + "): ");
        String category = scanner.nextLine();
        if (!category.isEmpty())
            e.setCategory(category);

        String amountStr = getStringInput("Enter new amount (" + e.getAmount() + "): ");
        if (!amountStr.isEmpty())
            e.setAmount(Double.parseDouble(amountStr));

        String dateStr = getStringInput("Enter new date (" + e.getDate() + "): ");
        if (!dateStr.isEmpty())
            e.setDate(LocalDate.parse(dateStr));

        System.out.println("Expense updated successfully!");
    }

    // Delete an expense
    private static void deleteExpense() {
        viewExpenses();
        if (expenses.isEmpty())
            return;

        int index = getIntInput("Enter expense number to delete: ") - 1;
        if (index < 0 || index >= expenses.size()) {
            System.out.println("Invalid expense number.");
            return;
        }
        expenses.remove(index);
        System.out.println("Expense deleted successfully!");
    }

    // View all expenses
    private static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        for (int i = 0; i < expenses.size(); i++) {
            System.out.println((i + 1) + ". " + expenses.get(i));
        }
    }

    // Search expenses by category or date
    private static void searchExpenses() {
        System.out.print("Search by category or date? (c/d): ");
        String option = scanner.nextLine().toLowerCase();
        if (option.equals("c")) {
            System.out.print("Enter category: ");
            String category = scanner.nextLine();
            boolean found = false;
            for (Expense e : expenses) {
                if (e.getCategory().equalsIgnoreCase(category)) {
                    System.out.println(e);
                    found = true;
                }
            }
            if (!found)
                System.out.println("No expenses found in category: " + category);
        } else if (option.equals("d")) {
            System.out.print("Enter date (YYYY-MM-DD): ");
            try {
                LocalDate date = LocalDate.parse(scanner.nextLine());
                boolean found = false;
                for (Expense e : expenses) {
                    if (e.getDate().equals(date)) {
                        System.out.println(e);
                        found = true;
                    }
                }
                if (!found)
                    System.out.println("No expenses found on: " + date);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format.");
            }
        } else {
            System.out.println("Invalid option.");
        }
    }

    // Calculate total spending
    private static void calculateTotals() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses to calculate.");
            return;
        }

        double total = 0;
        HashMap<String, Double> categoryTotals = new HashMap<>();

        for (Expense e : expenses) {
            total += e.getAmount();
            categoryTotals.put(e.getCategory(),
                    categoryTotals.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }

        System.out.println("Total spending: $" + total);
        System.out.println("Spending by category:");
        categoryTotals.forEach((cat, amt) -> System.out.println(cat + ": $" + amt));
    }

    // Save expenses to file
    private static void saveToFile() {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (Expense e : expenses) {
                writer.write(e.getDate() + "," + e.getCategory() + "," + e.getAmount() + "\n");
            }
            System.out.println("Expenses saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Load expenses from file
    private static void loadFromFile() {
        try (Scanner fileScanner = new Scanner(new File(FILE_NAME))) {
            expenses.clear();
            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split(",");
                expenses.add(new Expense(parts[1], Double.parseDouble(parts[2]), LocalDate.parse(parts[0])));
            }
            System.out.println("Expenses loaded from " + FILE_NAME);
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // Helper methods to handle user input safely
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
