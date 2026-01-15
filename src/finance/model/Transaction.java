package PersonalFinanceTracker.src.finance.model;

public abstract class Transaction {
    protected double amount;
    protected String description;

    public Transaction(double amount, String description) {
        this.amount = amount;
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public abstract String getType();
}