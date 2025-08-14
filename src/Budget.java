import java.util.HashMap;
import java.util.Map;

/**
 * Manages budget allocations for different expense categories.
 */
public class Budget {
    private Map<String, Double> categoryBudgets;
    
    public Budget() {
        categoryBudgets = new HashMap<>();
    }
    
    /**
     * Sets a budget amount for a specific category
     * @param category The expense category
     * @param amount The budget amount for that category
     */
    public void setBudget(String category, double amount) {
        categoryBudgets.put(category, amount);
    }
    
    /**
     * Gets the budget amount for a specific category
     * @param category The expense category
     * @return The budget amount, or 0 if no budget has been set
     */
    public double getBudget(String category) {
        return categoryBudgets.getOrDefault(category, 0.0);
    }
    
    /**
     * Removes a budget for a category
     * @param category The expense category
     */
    public void removeBudget(String category) {
        categoryBudgets.remove(category);
    }
    
    /**
     * Gets all budget categories and their amounts
     * @return Map of category names to budget amounts
     */
    public Map<String, Double> getAllBudgets() {
        return new HashMap<>(categoryBudgets);
    }
    
    /**
     * Calculates remaining budget for a category based on expenses
     * @param category The expense category
     * @param totalExpense The total amount spent in that category
     * @return Remaining budget amount (can be negative if over budget)
     */
    public double getRemainingBudget(String category, double totalExpense) {
        double budget = getBudget(category);
        return budget - totalExpense;
    }
}
