package PersonalFinanceTracker.src.finance.model;

public class Expense extends Transaction {
    private String category;

    public Expense(double amount, String description, String category) {
        super(amount, description);
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String getType() {
        return "Expense";
    }
}