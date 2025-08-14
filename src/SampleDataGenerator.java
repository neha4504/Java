import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to generate sample data for the Personal Finance Tracker application.
 */
public class SampleDataGenerator {
    
    /**
     * Creates sample transactions for demonstration purposes
     * @return List of sample transactions
     */
    public static List<Transaction> createSampleTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        
        // Sample income transactions
        transactions.add(new Transaction(3500.00, LocalDate.now().minusMonths(1), "Salary", "Monthly salary", Transaction.TransactionType.INCOME));
        transactions.add(new Transaction(3500.00, LocalDate.now(), "Salary", "Monthly salary", Transaction.TransactionType.INCOME));
        transactions.add(new Transaction(500.00, LocalDate.now().minusWeeks(2), "Freelance", "Website design project", Transaction.TransactionType.INCOME));
        transactions.add(new Transaction(100.00, LocalDate.now().minusDays(5), "Gift", "Birthday gift from mom", Transaction.TransactionType.INCOME));
        transactions.add(new Transaction(50.00, LocalDate.now().minusMonths(1), "Interest", "Bank account interest", Transaction.TransactionType.INCOME));
        
        // Sample expense transactions for current month
        transactions.add(new Transaction(1200.00, LocalDate.now().minusDays(3), "Housing", "Monthly rent", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(85.50, LocalDate.now().minusDays(5), "Utilities", "Electricity bill", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(65.00, LocalDate.now().minusDays(4), "Utilities", "Water bill", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(45.00, LocalDate.now().minusDays(6), "Utilities", "Internet bill", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(55.75, LocalDate.now().minusDays(2), "Transportation", "Gas", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(120.30, LocalDate.now().minusDays(7), "Food", "Grocery shopping", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(65.25, LocalDate.now().minusDays(3), "Food", "Grocery shopping", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(35.48, LocalDate.now().minusDays(1), "Food", "Takeout dinner", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(10.99, LocalDate.now().minusDays(4), "Entertainment", "Movie streaming subscription", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(45.00, LocalDate.now().minusWeeks(1), "Entertainment", "Concert tickets", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(120.00, LocalDate.now().minusDays(10), "Healthcare", "Doctor visit", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(35.99, LocalDate.now().minusDays(8), "Healthcare", "Prescription medication", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(89.50, LocalDate.now().minusDays(5), "Shopping", "New shoes", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(150.00, LocalDate.now().minusDays(12), "Shopping", "Clothes", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(20.00, LocalDate.now().minusDays(2), "Personal Care", "Haircut", Transaction.TransactionType.EXPENSE));
        
        // Sample expenses from previous month
        transactions.add(new Transaction(1200.00, LocalDate.now().minusMonths(1).withDayOfMonth(5), "Housing", "Monthly rent", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(80.25, LocalDate.now().minusMonths(1).withDayOfMonth(8), "Utilities", "Electricity bill", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(60.00, LocalDate.now().minusMonths(1).withDayOfMonth(9), "Utilities", "Water bill", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(45.00, LocalDate.now().minusMonths(1).withDayOfMonth(10), "Utilities", "Internet bill", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(70.35, LocalDate.now().minusMonths(1).withDayOfMonth(15), "Transportation", "Gas", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(220.45, LocalDate.now().minusMonths(1).withDayOfMonth(12), "Food", "Grocery shopping", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(25.80, LocalDate.now().minusMonths(1).withDayOfMonth(18), "Food", "Restaurant dinner", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(10.99, LocalDate.now().minusMonths(1).withDayOfMonth(2), "Entertainment", "Movie streaming subscription", Transaction.TransactionType.EXPENSE));
        transactions.add(new Transaction(15.00, LocalDate.now().minusMonths(1).withDayOfMonth(20), "Entertainment", "App purchase", Transaction.TransactionType.EXPENSE));
        
        return transactions;
    }
    
    /**
     * Sets up sample budgets for demonstration purposes
     * @param financeTracker The finance tracker to configure with sample budgets
     */
    public static void setupSampleBudgets(FinanceTracker financeTracker) {
        // Set up sample budgets for categories
        financeTracker.setBudget("Housing", 1200.00);
        financeTracker.setBudget("Food", 400.00);
        financeTracker.setBudget("Transportation", 150.00);
        financeTracker.setBudget("Utilities", 200.00);
        financeTracker.setBudget("Entertainment", 100.00);
        financeTracker.setBudget("Healthcare", 150.00);
        financeTracker.setBudget("Shopping", 200.00);
        financeTracker.setBudget("Personal Care", 50.00);
        financeTracker.setBudget("Education", 100.00);
    }
}
