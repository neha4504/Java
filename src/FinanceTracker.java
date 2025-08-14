import java.io.IOException;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Main class that integrates all components of the Personal Finance Tracker.
 */
public class FinanceTracker {
    private List<Transaction> transactions;
    private Budget budget;
    private FileManager fileManager;
    private ReportGenerator reportGenerator;
    
    public FinanceTracker() {
        this.transactions = new ArrayList<>();
        this.budget = new Budget();
        this.fileManager = new FileManager();
        this.reportGenerator = new ReportGenerator();
        
        // Load saved data
        loadData();
    }
    
    /**
     * Loads transaction and budget data from files
     */
    private void loadData() {
        try {
            transactions = fileManager.loadTransactions();
            Map<String, Double> budgetData = fileManager.loadBudgets();
            
            for (Map.Entry<String, Double> entry : budgetData.entrySet()) {
                budget.setBudget(entry.getKey(), entry.getValue());
            }
            
            System.out.println("Data loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
    
    /**
     * Saves transaction and budget data to files
     */
    public void saveData() {
        try {
            fileManager.saveTransactions(transactions);
            fileManager.saveBudgets(budget.getAllBudgets());
            
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    /**
     * Adds a new transaction
     * @param transaction The transaction to add
     */
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    
    /**
     * Removes a transaction by index
     * @param index The index of the transaction to remove
     * @return true if successful, false if index is out of bounds
     */
    public boolean removeTransaction(int index) {
        if (index >= 0 && index < transactions.size()) {
            transactions.remove(index);
            return true;
        }
        return false;
    }
    
    /**
     * Sets a budget for a category
     * @param category The category
     * @param amount The budget amount
     */
    public void setBudget(String category, double amount) {
        budget.setBudget(category, amount);
    }
    
    /**
     * Gets a budget for a category
     * @param category The category
     * @return The budget amount
     */
    public double getBudget(String category) {
        return budget.getBudget(category);
    }
    
    /**
     * Removes a budget for a category
     * @param category The category
     */
    public void removeBudget(String category) {
        budget.removeBudget(category);
    }
    
    /**
     * Gets all categories that have budgets set
     * @return Map of categories and their budget amounts
     */
    public Map<String, Double> getAllBudgets() {
        return budget.getAllBudgets();
    }
    
    /**
     * Gets all transactions
     * @return List of all transactions
     */
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }
    
    /**
     * Gets transactions filtered by type (income/expense)
     * @param type The transaction type
     * @return List of filtered transactions
     */
    public List<Transaction> getTransactionsByType(Transaction.TransactionType type) {
        List<Transaction> result = new ArrayList<>();
        
        for (Transaction t : transactions) {
            if (t.getType() == type) {
                result.add(t);
            }
        }
        
        return result;
    }
    
    /**
     * Gets transactions filtered by category
     * @param category The category
     * @return List of filtered transactions
     */
    public List<Transaction> getTransactionsByCategory(String category) {
        List<Transaction> result = new ArrayList<>();
        
        for (Transaction t : transactions) {
            if (t.getCategory().equalsIgnoreCase(category)) {
                result.add(t);
            }
        }
        
        return result;
    }
    
    /**
     * Calculates total spent in each category
     * @return Map of category names to total spent amounts
     */
    public Map<String, Double> getCategoryTotals() {
        Map<String, Double> categoryTotals = new HashMap<>();
        
        for (Transaction t : transactions) {
            if (t.getType() == Transaction.TransactionType.EXPENSE) {
                String category = t.getCategory();
                double currentTotal = categoryTotals.getOrDefault(category, 0.0);
                categoryTotals.put(category, currentTotal + t.getAmount());
            }
        }
        
        return categoryTotals;
    }
    
    /**
     * Calculates remaining budget for each category
     * @return Map of category names to remaining budget amounts
     */
    public Map<String, Double> getRemainingBudgets() {
        Map<String, Double> categoryTotals = getCategoryTotals();
        Map<String, Double> remainingBudgets = new HashMap<>();
        
        for (String category : categoryTotals.keySet()) {
            double spent = categoryTotals.get(category);
            double budgetAmount = budget.getBudget(category);
            remainingBudgets.put(category, budgetAmount - spent);
        }
        
        // Add categories that have budgets but no expenses
        for (Map.Entry<String, Double> entry : budget.getAllBudgets().entrySet()) {
            String category = entry.getKey();
            if (!remainingBudgets.containsKey(category)) {
                remainingBudgets.put(category, entry.getValue());
            }
        }
        
        return remainingBudgets;
    }
    
    /**
     * Generates a monthly report
     * @param month The month
     * @param year The year
     * @return The monthly report
     */
    public ReportGenerator.MonthlyReport getMonthlyReport(Month month, int year) {
        return reportGenerator.generateMonthlyReport(transactions, month, year);
    }
    
    /**
     * Generates a yearly report
     * @param year The year
     * @return The yearly report
     */
    public ReportGenerator.YearlyReport getYearlyReport(int year) {
        return reportGenerator.generateYearlyReport(transactions, year);
    }
}
