import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a financial transaction with an amount, date, category, and description.
 */
public class Transaction {
    private double amount;
    private LocalDate date;
    private String category;
    private String description;
    private TransactionType type;
    
    // Enum for transaction types
    public enum TransactionType {
        INCOME, EXPENSE
    }
    
    public Transaction(double amount, LocalDate date, String category, String description, TransactionType type) {
        this.amount = amount;
        this.date = date;
        this.category = category;
        this.description = description;
        this.type = type;
    }
    
    // Getters and setters
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public TransactionType getType() {
        return type;
    }
    
    public void setType(TransactionType type) {
        this.type = type;
    }
    
    // Returns a CSV formatted string of the transaction
    public String toCsvString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return String.format("%f,%s,%s,%s,%s", 
                amount, 
                date.format(formatter), 
                category, 
                description, 
                type.toString());
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String typeStr = (type == TransactionType.INCOME) ? "Income" : "Expense";
        String amountStr = String.format("$%.2f", Math.abs(amount));
        
        return String.format("[%s] %s: %s - %s (%s)", 
                date.format(formatter), 
                typeStr, 
                amountStr, 
                description, 
                category);
    }
}
