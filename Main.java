import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        ExpenseManager manager = new ExpenseManager();
        int idCounter = 1;
        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     PERSONAL EXPENSE TRACKER");
            System.out.println("================================");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. View Total Expenses");
            System.out.println("6. Exit");
            System.out.println("================================");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:

                    double amount;

                    do {
                        amount = readDouble("Enter amount: ");

                        if (amount <= 0) {
                            System.out.println("Amount must be greater than zero!");
                        }

                    } while (amount <= 0);

                    System.out.print("Enter category: ");
                    String category = scanner.nextLine();

                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();

                    Expense expense = new Expense(
                        idCounter++,
                        amount,
                        category,
                        description,
                        LocalDate.now()
                    );

                    manager.addExpense(expense);
                    break;

                case 2:

                    manager.viewExpenses();
                    break;

                case 3:

                    System.out.print("Enter category to search: ");
                    String searchCategory = scanner.nextLine();

                    manager.searchByCategory(searchCategory);
                    break;

                case 4:

                    int deleteId = readInteger("Enter Expense ID: ");

                    manager.deleteExpense(deleteId);
                    break;

                case 5:

                    System.out.println(
                        "Total Expenses: Rs. " + manager.calculateTotal()
                    );
                    break;

                case 6:

                    System.out.println("Thank you for using Expense Tracker!");
                    break;

                default:

                    System.out.println("Invalid choice! Select between 1 and 6.");
            }

        } while (choice != 6);

        scanner.close();
    }

    public static int readInteger(String message) {

        while (true) {

            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    public static double readDouble(String message) {

        while (true) {

            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }
    }
}
