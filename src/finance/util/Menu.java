package PersonalFinanceTracker.src.finance.util;

import PersonalFinanceTracker.src.finance.service.FinanceManager;
import java.util.Scanner;

public class Menu {
    private FinanceManager manager;
    private Scanner scanner = new Scanner(System.in);

    public Menu(FinanceManager manager) {
        this.manager = manager;
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Personal Finance Tracker ---");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Transactions");
            System.out.println("4. View Summary");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addIncome();
                case 2 -> addExpense();
                case 3 -> manager.printAllTransactions();
                case 4 -> manager.printSummary();
                case 5 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void addIncome() {
        System.out.print("Amount: £");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        manager.addIncome(amount, description);
    }

    private void addExpense() {
        System.out.print("Amount: £");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        manager.addExpense(amount, description, category);
    }
}