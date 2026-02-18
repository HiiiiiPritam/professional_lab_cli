import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class ExpenseManager {

    public ExpenseManager() {
        DatabaseHelper.initializeDatabase();
    }

    public void addExpense(String desc, double amount, String category) {
        DatabaseHelper.addExpense(new Expense(desc, amount, category.toUpperCase()));
    }

    public void deleteExpense(int id) {
        DatabaseHelper.deleteExpense(id);
    }

    public List<Expense> getAllExpenses() {
        return DatabaseHelper.getAllExpenses();
    }

    public double getTotalSpending() {
        return getAllExpenses().stream().mapToDouble(Expense::getAmount).sum();
    }

    public Map<String, Double> getCategoryWiseSpending() {
        return getAllExpenses().stream()
            .collect(Collectors.groupingBy(
                Expense::getCategory, 
                Collectors.summingDouble(Expense::getAmount)
            ));
    }
}
