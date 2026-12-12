import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        int choice;
        int idCounter = 1;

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

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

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

                    System.out.print("Enter Expense ID to delete: ");
                    int deleteId = scanner.nextInt();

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

                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
