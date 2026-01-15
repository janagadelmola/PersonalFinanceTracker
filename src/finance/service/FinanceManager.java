package PersonalFinanceTracker.src.finance.service;

import PersonalFinanceTracker.src.finance.model.*;
import java.util.*;

public class FinanceManager {
    private List<Transaction> transactions = new ArrayList<>();

    public void addIncome(double amount, String description) {
        transactions.add(new Income(amount, description));
    }

    public void addExpense(double amount, String description, String category) {
        transactions.add(new Expense(amount, description, category));
    }

    public void printAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded.");
            return;
        }

        for (Transaction t : transactions) {
            System.out.print(t.getType() + " | " + t.getDescription() + " | £" + t.getAmount());
            if (t instanceof Expense e) {
                System.out.print(" | Category: " + e.getCategory());
            }
            System.out.println();
        }
    }

    public void printSummary() {
        double incomeTotal = 0;
        double expenseTotal = 0;
        Map<String, Double> categoryTotals = new HashMap<>();

        for (Transaction t : transactions) {
            if (t instanceof Income) {
                incomeTotal += t.getAmount();
            } else if (t instanceof Expense e) {
                expenseTotal += e.getAmount();
                categoryTotals.put(
                    e.getCategory(),
                    categoryTotals.getOrDefault(e.getCategory(), 0.0) + e.getAmount()
                );
            }
        }

        System.out.println("\n--- Financial Summary ---");
        System.out.println("Total Income: £" + incomeTotal);
        System.out.println("Total Expenses: £" + expenseTotal);
        System.out.println("Balance: £" + (incomeTotal - expenseTotal));

        System.out.println("\nSpending by Category:");
        for (String category : categoryTotals.keySet()) {
            System.out.println(category + ": £" + categoryTotals.get(category));
        }
    }
}