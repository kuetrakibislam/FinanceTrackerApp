package Module7.Assignment;

import java.util.HashSet;
import java.util.Set;

public class Transaction {
    private final String id;          // immutable & unique
    private String type;        // must be "INCOME" or "EXPENSE"
    private double amount;      // must be positive
    private String description; // brief description
    private String date;        // YYYY-MM-DD

    public Transaction(String id, String type, double amount, String description, String date) {
        // Validate id
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty.");
        }
        this.id = id;

        this.type = type;

        this.amount = amount;

        this.description = description;

        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return String.format("%-12s | %-7s | %10.2f | %-20s | %s",
                id, type, amount, description, date);
    }
}
