import java.util.Map;
import java.util.Scanner;

public class Main {
    private static ExpenseManager manager = new ExpenseManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   $$ SMART EXPENSE TRACKER CLI $$");
        System.out.println("=========================================");

        while (true) {
            System.out.println("\nMENU:");
            System.out.println("1. Add Expense");
            System.out.println("2. View History");
            System.out.println("3. View Dashboard (Charts)");
            System.out.println("4. Delete Expense");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1": addExpenseFlow(); break;
                case "2": viewHistory(); break;
                case "3": viewDashboard(); break;
                case "4": deleteExpenseFlow(); break;
                case "5": 
                    System.out.println("Goodbye! Save money!"); 
                    return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void addExpenseFlow() {
        try {
            System.out.print("Description (e.g., Lunch): ");
            String desc = scanner.nextLine();
            
            System.out.print("Amount ($): ");
            // Handle parsing safely
            double amount = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.print("Category (FOOD, TRAVEL, BILLS, OTHER): ");
            String category = scanner.nextLine();

            manager.addExpense(desc, amount, category);
            System.out.println(">> Expense Added Successfully!");
        } catch (NumberFormatException e) {
            System.out.println(">> Error: Please enter a valid number for amount.");
        }
    }

    private static void deleteExpenseFlow() {
        viewHistory();
        if (manager.getAllExpenses().isEmpty()) return;

        System.out.print("\nEnter Expense ID (from first column) to delete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            manager.deleteExpense(id); 
            System.out.println(">> Entry deleted.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        }
    }

    private static void viewHistory() {
        System.out.println("\n--- Expense History ---");
        var list = manager.getAllExpenses();
        if (list.isEmpty()) {
            System.out.println("(No records found)");
        } else {
            System.out.printf("%-5s | %-10s | %-20s | %-10s | %s%n", "ID", "CATEGORY", "DESCRIPTION", "AMOUNT", "DATE");
            System.out.println("-------------------------------------------------------------------------");
            for (Expense e : list) {
                System.out.printf("%-5d | %-10s | %-20s | $%-9.2f | %s%n", 
                    e.getId(), e.getCategory(), e.getDescription(), e.getAmount(), e.getDate());
            }
        }
    }

    private static void viewDashboard() {
        System.out.println("\n--- FINANCIAL DASHBOARD ---");
        System.out.printf("Total Spending: $%.2f%n", manager.getTotalSpending());
        
        System.out.println("\n[Spending by Category]");
        Map<String, Double> stats = manager.getCategoryWiseSpending();
        
        if (stats.isEmpty()) {
            System.out.println("(No data to show charts)");
            return;
        }

        // Find max for scaling
        double maxVal = stats.values().stream().mapToDouble(d -> d).max().orElse(1.0);

        for (Map.Entry<String, Double> entry : stats.entrySet()) {
            String cat = entry.getKey();
            double val = entry.getValue();
            
            // ASCII Bar Chart Logic
            // Max bar length = 20 chars
            int barLength = (int) ((val / maxVal) * 20);
            String bar = "#".repeat(barLength);
            
            System.out.printf("%-10s | %-20s ($%.2f)%n", cat, bar, val);
        }
        System.out.println("---------------------------");
    }
}
