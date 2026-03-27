import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.UUID;

public class ExpenseTracker {
    private ArrayList<Expense> expenses;
    private double monthlyBudget;
    
    private static final String EXPENSES_FILE = "expenses.csv";
    private static final String BUDGET_FILE = "budget.txt";

    public ExpenseTracker() {
        this.expenses = new ArrayList<>();
        this.monthlyBudget = 0.0;
        
        loadFromFile();
        loadBudget();
    }

    public void setBudget(double amount) {
        this.monthlyBudget = amount;
        saveBudget();
    }

    public void addExpense(String description, double amount, String category, String date) {
        String uniqueId = UUID.randomUUID().toString().substring(0, 6);
        
        Expense newExpense = new Expense(uniqueId, description, amount, category, date);
        expenses.add(newExpense);
        
        saveToFile(); 
    }

    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found. Your tracker is currently empty.");
            return;
        }

        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.println("                                         ALL EXPENSES                                            ");
        System.out.println("-------------------------------------------------------------------------------------------------");
        
        for (Expense expense : expenses) {
            System.out.println(expense.toString());
        }
        System.out.println("-------------------------------------------------------------------------------------------------");
    }

    public void viewSummary() {
        double totalExpenses = 0.0;

        for (Expense expense : expenses) {
            totalExpenses += expense.getAmount();
        }

        double remainingBudget = monthlyBudget - totalExpenses;

        System.out.println("========================================");
        System.out.println("           EXPENSE SUMMARY              ");
        System.out.println("========================================");
        System.out.printf("Total Budget:       $%,.2f%n", monthlyBudget);
        System.out.printf("Total Expenses:     $%,.2f%n", totalExpenses);
        
        if (remainingBudget < 0) {
            System.out.printf("Remaining Budget:  -$%,.2f (OVER BUDGET!)%n", Math.abs(remainingBudget));
        } else {
            System.out.printf("Remaining Budget:   $%,.2f%n", remainingBudget);
        }
        System.out.println("========================================");
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(EXPENSES_FILE))) {
            for (Expense expense : expenses) {
                writer.println(expense.getId() + "," +
                               expense.getDescription() + "," +
                               expense.getAmount() + "," +
                               expense.getCategory() + "," +
                               expense.getDate());
            }
        } catch (IOException e) {
            System.err.println("Error saving expenses to file: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(EXPENSES_FILE);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String id = parts[0];
                    String desc = parts[1];
                    double amt = Double.parseDouble(parts[2]);
                    String cat = parts[3];
                    String date = parts[4];
                    
                    expenses.add(new Expense(id, desc, amt, cat, date));
                }
            }
        } catch (IOException e) {
             System.err.println("Error loading expenses from file: " + e.getMessage());
        } catch (NumberFormatException e) {
             System.err.println("Error parsing numeric data in file: " + e.getMessage());
        }
    }

    private void saveBudget() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BUDGET_FILE))) {
            writer.println(monthlyBudget);
        } catch (IOException e) {
            System.err.println("Error saving budget: " + e.getMessage());
        }
    }

    private void loadBudget() {
        File file = new File(BUDGET_FILE);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                monthlyBudget = Double.parseDouble(reader.readLine());
            } catch (Exception e) {
                monthlyBudget = 0.0;
            }
        }
    }
}
