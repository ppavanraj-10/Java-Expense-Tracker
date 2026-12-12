import java.util.ArrayList;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.Base64;

public class ExpenseManager {

    private ArrayList<Expense> expenses = new ArrayList<>();

    private final String FILE_NAME = "expenses.txt";

    public ExpenseManager() {
        loadExpenses();
    }

    // Add Expense
    public void addExpense(Expense expense) {

        expenses.add(expense);
        saveExpenses();

        System.out.println("Expense added successfully!");
    }

    // View Expenses
    public void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses found!");
            return;
        }

        for (Expense expense : expenses) {
            expense.displayExpense();
        }
    }

    // Calculate Total
    public double calculateTotal() {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    // Search by Category
    public void searchByCategory(String category) {

        boolean found = false;

        for (Expense expense : expenses) {

            if (expense.getCategory().equalsIgnoreCase(category)) {
                expense.displayExpense();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found!");
        }
    }

    // Delete Expense
    public void deleteExpense(int id) {

        boolean removed = expenses.removeIf(
            expense -> expense.getId() == id
        );

        if (removed) {
            saveExpenses();
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Expense ID not found!");
        }
    }

    // Generate Next ID
    public int getNextId() {

        int maxId = 0;

        for (Expense expense : expenses) {
            maxId = Math.max(maxId, expense.getId());
        }

        return maxId + 1;
    }

    // Save Expenses to File
    private void saveExpenses() {

        try (BufferedWriter writer =
                 Files.newBufferedWriter(Paths.get(FILE_NAME))) {

            for (Expense expense : expenses) {

                String category = Base64.getEncoder().encodeToString(
                    expense.getCategory().getBytes("UTF-8")
                );

                String description = Base64.getEncoder().encodeToString(
                    expense.getDescription().getBytes("UTF-8")
                );

                writer.write(
                    expense.getId() + "|" +
                    expense.getAmount() + "|" +
                    category + "|" +
                    description + "|" +
                    expense.getDate()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    // Load Expenses from File
    private void loadExpenses() {

        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    int id = Integer.parseInt(data[0]);
                    double amount = Double.parseDouble(data[1]);

                    String category = new String(
                        Base64.getDecoder().decode(data[2]), "UTF-8"
                    );

                    String description = new String(
                        Base64.getDecoder().decode(data[3]), "UTF-8"
                    );

                    LocalDate date = LocalDate.parse(data[4]);

                    Expense expense = new Expense(
                        id, amount, category, description, date
                    );

                    expenses.add(expense);

                } catch (Exception e) {
                    System.out.println("Skipping invalid expense record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
    }
}
