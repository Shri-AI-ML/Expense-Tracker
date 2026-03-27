import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExpenseTracker tracker = new ExpenseTracker();
        boolean isRunning = true;

        System.out.println("========================================");
        System.out.println("   PERSONAL MICRO-EXPENSE TRACKER       ");
        System.out.println("========================================");
        System.out.println("Welcome! Data loaded successfully.\n");

        while (isRunning) {
            System.out.println("----------------------------------------");
            System.out.println("              MAIN MENU                 ");
            System.out.println("----------------------------------------");
            System.out.println("1. Set Monthly Budget");
            System.out.println("2. Add New Expense");
            System.out.println("3. View All Expenses");
            System.out.println("4. View Expense Summary");
            System.out.println("5. Exit");
            System.out.print("Please enter your choice (1-5): ");

            int choice = -1;

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] Invalid input! Please enter a numerical digit (1-5).");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter your total monthly budget: $");
                    try {
                        double budget = scanner.nextDouble();
                        scanner.nextLine();
                        
                        if (budget < 0) {
                            System.out.println("[ERROR] Budget cannot be a negative amount.");
                        } else {
                            tracker.setBudget(budget);
                            System.out.println("[SUCCESS] Monthly budget updated!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("[ERROR] Invalid numeric format! Please try again.");
                        scanner.nextLine();
                    }
                    break;

                case 2:
                    System.out.println("\n--- Add a New Expense ---");
                    
                    System.out.print("Description (e.g., Groceries, Coffee): ");
                    String description = scanner.nextLine();

                    System.out.print("Amount ($): ");
                    double amount = 0;
                    try {
                        amount = scanner.nextDouble();
                        scanner.nextLine();
                        
                        if (amount < 0) {
                            System.out.println("[ERROR] Expense amount cannot be negative.");
                            break; 
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("[ERROR] Invalid amount! Expense not added. Please use numbers.");
                        scanner.nextLine();
                        break;
                    }

                    System.out.print("Category (e.g., Food, Transport, Bills): ");
                    String category = scanner.nextLine();

                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();

                    tracker.addExpense(description, amount, category, date);
                    System.out.println("[SUCCESS] Expense securely added and saved!");
                    break;

                case 3:
                    System.out.println();
                    tracker.viewAllExpenses();
                    break;

                case 4:
                    System.out.println();
                    tracker.viewSummary();
                    break;

                case 5:
                    System.out.println("\nExiting Tracker. Rest assured, all data has been saved. Goodbye!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("\n[ERROR] Unknown choice. Please pick an option exactly between 1 and 5.");
            }
            
            System.out.println();
        }
        
        scanner.close();
    }
}
