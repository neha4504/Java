import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Console-based user interface for the Personal Finance Tracker.
 */
public class FinanceTrackerConsole {
    private FinanceTracker financeTracker;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    private static final String[] DEFAULT_CATEGORIES = {
        "Food", "Transportation", "Housing", "Utilities", "Entertainment", 
        "Healthcare", "Shopping", "Education", "Personal Care", "Other"
    };
    
    public FinanceTrackerConsole() {
        this(false);
    }
    
    public FinanceTrackerConsole(boolean useSampleData) {
        this.financeTracker = new FinanceTracker();
        this.scanner = new Scanner(System.in);
        
        if (useSampleData) {
            loadSampleData();
            System.out.println("Sample data loaded successfully!");
        }
    }
    
    /**
     * Loads sample data for demonstration purposes
     */
    private void loadSampleData() {
        // Add sample transactions
        List<Transaction> sampleTransactions = SampleDataGenerator.createSampleTransactions();
        for (Transaction transaction : sampleTransactions) {
            financeTracker.addTransaction(transaction);
        }
        
        // Set up sample budgets
        SampleDataGenerator.setupSampleBudgets(financeTracker);
        
        // Save the sample data
        financeTracker.saveData();
    }
    
    /**
     * Starts the finance tracker application
     */
    public void start() {
        boolean running = true;
        
        System.out.println("Welcome to the Personal Finance Tracker!");
        
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addTransaction();
                    break;
                case 2:
                    viewTransactions();
                    break;
                case 3:
                    removeTransaction();
                    break;
                case 4:
                    manageBudgets();
                    break;
                case 5:
                    viewReports();
                    break;
                case 0:
                    running = false;
                    financeTracker.saveData();
                    System.out.println("Thank you for using the Personal Finance Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the main menu options
     */
    private void displayMainMenu() {
        System.out.println("\n===== PERSONAL FINANCE TRACKER =====");
        System.out.println("1. Add Transaction");
        System.out.println("2. View Transactions");
        System.out.println("3. Remove Transaction");
        System.out.println("4. Manage Budgets");
        System.out.println("5. View Reports");
        System.out.println("0. Exit");
        System.out.println("===================================");
    }
    
    /**
     * Handles adding a new transaction
     */
    private void addTransaction() {
        System.out.println("\n----- ADD TRANSACTION -----");
        
        // Get transaction type
        System.out.println("Transaction Type:");
        System.out.println("1. Income");
        System.out.println("2. Expense");
        int typeChoice = getIntInput("Enter choice (1-2): ");
        
        Transaction.TransactionType type;
        if (typeChoice == 1) {
            type = Transaction.TransactionType.INCOME;
        } else if (typeChoice == 2) {
            type = Transaction.TransactionType.EXPENSE;
        } else {
            System.out.println("Invalid choice. Returning to main menu.");
            return;
        }
        
        // Get amount
        double amount = getDoubleInput("Enter amount: $");
        
        // Get date
        LocalDate date = getDateInput("Enter date (yyyy-MM-dd) or 'today': ");
        if (date == null) {
            return;
        }
        
        // Get category
        String category;
        if (type == Transaction.TransactionType.EXPENSE) {
            category = getCategoryInput();
        } else {
            category = getStringInput("Enter income category (e.g., Salary, Freelance): ");
        }
        
        // Get description
        String description = getStringInput("Enter description: ");
        
        // Create and add transaction
        Transaction transaction = new Transaction(amount, date, category, description, type);
        financeTracker.addTransaction(transaction);
        
        System.out.println("Transaction added successfully!");
        financeTracker.saveData();
    }
    
    /**
     * Displays category options and gets user selection
     * @return The selected category name
     */
    private String getCategoryInput() {
        System.out.println("Select category:");
        
        for (int i = 0; i < DEFAULT_CATEGORIES.length; i++) {
            System.out.printf("%d. %s%n", i + 1, DEFAULT_CATEGORIES[i]);
        }
        System.out.println("0. Custom category");
        
        int categoryChoice = getIntInput("Enter choice: ");
        
        if (categoryChoice >= 1 && categoryChoice <= DEFAULT_CATEGORIES.length) {
            return DEFAULT_CATEGORIES[categoryChoice - 1];
        } else if (categoryChoice == 0) {
            return getStringInput("Enter custom category: ");
        } else {
            System.out.println("Invalid choice. Using 'Other' as category.");
            return "Other";
        }
    }
    
    /**
     * Handles viewing transactions
     */
    private void viewTransactions() {
        System.out.println("\n----- VIEW TRANSACTIONS -----");
        System.out.println("1. View All Transactions");
        System.out.println("2. View Income Only");
        System.out.println("3. View Expenses Only");
        System.out.println("4. View by Category");
        System.out.println("0. Back to Main Menu");
        
        int choice = getIntInput("Enter choice: ");
        List<Transaction> transactionsToShow;
        
        switch (choice) {
            case 1:
                transactionsToShow = financeTracker.getAllTransactions();
                displayTransactions("All Transactions", transactionsToShow);
                break;
            case 2:
                transactionsToShow = financeTracker.getTransactionsByType(Transaction.TransactionType.INCOME);
                displayTransactions("Income Transactions", transactionsToShow);
                break;
            case 3:
                transactionsToShow = financeTracker.getTransactionsByType(Transaction.TransactionType.EXPENSE);
                displayTransactions("Expense Transactions", transactionsToShow);
                break;
            case 4:
                String category = getCategoryInput();
                transactionsToShow = financeTracker.getTransactionsByCategory(category);
                displayTransactions("Transactions in category: " + category, transactionsToShow);
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    /**
     * Displays a list of transactions
     * @param title Title for the list
     * @param transactions The transactions to display
     */
    private void displayTransactions(String title, List<Transaction> transactions) {
        System.out.println("\n--- " + title + " ---");
        
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        double total = 0;
        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            System.out.printf("%d. %s%n", i + 1, t.toString());
            
            // For calculating totals, income is positive and expense is negative
            if (t.getType() == Transaction.TransactionType.INCOME) {
                total += t.getAmount();
            } else {
                total -= t.getAmount();
            }
        }
        
        System.out.println("----------------------------");
        System.out.printf("Total: $%.2f%n", total);
        
        // Wait for user to press Enter
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    /**
     * Handles removing a transaction
     */
    private void removeTransaction() {
        List<Transaction> transactions = financeTracker.getAllTransactions();
        
        if (transactions.isEmpty()) {
            System.out.println("No transactions to remove.");
            return;
        }
        
        displayTransactions("All Transactions", transactions);
        
        int index = getIntInput("Enter the number of the transaction to remove (0 to cancel): ");
        
        if (index == 0) {
            return;
        }
        
        if (index >= 1 && index <= transactions.size()) {
            if (financeTracker.removeTransaction(index - 1)) {
                System.out.println("Transaction removed successfully!");
                financeTracker.saveData();
            } else {
                System.out.println("Failed to remove transaction.");
            }
        } else {
            System.out.println("Invalid transaction number.");
        }
    }
    
    /**
     * Handles budget management
     */
    private void manageBudgets() {
        boolean managingBudgets = true;
        
        while (managingBudgets) {
            System.out.println("\n----- MANAGE BUDGETS -----");
            System.out.println("1. View All Budgets");
            System.out.println("2. Set Budget for Category");
            System.out.println("3. Remove Budget for Category");
            System.out.println("4. View Budget Status");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter choice: ");
            
            switch (choice) {
                case 1:
                    viewAllBudgets();
                    break;
                case 2:
                    setBudget();
                    break;
                case 3:
                    removeBudget();
                    break;
                case 4:
                    viewBudgetStatus();
                    break;
                case 0:
                    managingBudgets = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    /**
     * Displays all budgets
     */
    private void viewAllBudgets() {
        Map<String, Double> budgets = financeTracker.getAllBudgets();
        
        System.out.println("\n--- All Budgets ---");
        
        if (budgets.isEmpty()) {
            System.out.println("No budgets set.");
            return;
        }
        
        for (Map.Entry<String, Double> entry : budgets.entrySet()) {
            System.out.printf("%s: $%.2f%n", entry.getKey(), entry.getValue());
        }
    }
    
    /**
     * Handles setting a budget for a category
     */
    private void setBudget() {
        String category = getCategoryInput();
        double amount = getDoubleInput("Enter budget amount for " + category + ": $");
        
        financeTracker.setBudget(category, amount);
        System.out.println("Budget set successfully!");
        financeTracker.saveData();
    }
    
    /**
     * Handles removing a budget for a category
     */
    private void removeBudget() {
        Map<String, Double> budgets = financeTracker.getAllBudgets();
        
        if (budgets.isEmpty()) {
            System.out.println("No budgets to remove.");
            return;
        }
        
        System.out.println("\n--- Remove Budget ---");
        int i = 1;
        String[] categories = new String[budgets.size()];
        
        for (String category : budgets.keySet()) {
            System.out.printf("%d. %s: $%.2f%n", i, category, budgets.get(category));
            categories[i - 1] = category;
            i++;
        }
        
        int choice = getIntInput("Enter the number of the budget to remove (0 to cancel): ");
        
        if (choice == 0) {
            return;
        }
        
        if (choice >= 1 && choice <= categories.length) {
            String category = categories[choice - 1];
            financeTracker.removeBudget(category);
            System.out.println("Budget for " + category + " removed successfully!");
            financeTracker.saveData();
        } else {
            System.out.println("Invalid choice.");
        }
    }
    
    /**
     * Displays budget status (spent vs. budgeted)
     */
    private void viewBudgetStatus() {
        Map<String, Double> remainingBudgets = financeTracker.getRemainingBudgets();
        Map<String, Double> categoryTotals = financeTracker.getCategoryTotals();
        Map<String, Double> allBudgets = financeTracker.getAllBudgets();
        
        System.out.println("\n--- Budget Status ---");
        
        if (remainingBudgets.isEmpty() && allBudgets.isEmpty()) {
            System.out.println("No budgets set.");
            return;
        }
        
        System.out.println("Category\tBudget\t\tSpent\t\tRemaining");
        System.out.println("--------------------------------------------------------------");
        
        for (String category : allBudgets.keySet()) {
            double budget = allBudgets.get(category);
            double spent = categoryTotals.getOrDefault(category, 0.0);
            double remaining = remainingBudgets.getOrDefault(category, budget);
            
            System.out.printf("%-15s\t$%-10.2f\t$%-10.2f\t$%-10.2f", 
                    category, budget, spent, remaining);
            
            // Show warning if over budget
            if (remaining < 0) {
                System.out.print(" (OVER BUDGET!)");
            }
            
            System.out.println();
        }
    }
    
    /**
     * Handles viewing reports
     */
    private void viewReports() {
        System.out.println("\n----- VIEW REPORTS -----");
        System.out.println("1. Monthly Report");
        System.out.println("2. Yearly Report");
        System.out.println("0. Back to Main Menu");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1:
                viewMonthlyReport();
                break;
            case 2:
                viewYearlyReport();
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    /**
     * Displays a monthly report
     */
    private void viewMonthlyReport() {
        System.out.println("\n--- Monthly Report ---");
        
        // Get month
        System.out.println("Select month:");
        for (int i = 1; i <= 12; i++) {
            System.out.printf("%d. %s%n", i, Month.of(i));
        }
        
        int monthNum = getIntInput("Enter month number (1-12): ");
        if (monthNum < 1 || monthNum > 12) {
            System.out.println("Invalid month.");
            return;
        }
        
        Month month = Month.of(monthNum);
        
        // Get year
        int year = getIntInput("Enter year: ");
        
        ReportGenerator.MonthlyReport report = financeTracker.getMonthlyReport(month, year);
        System.out.println(report);
        
        // Wait for user to press Enter
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    /**
     * Displays a yearly report
     */
    private void viewYearlyReport() {
        System.out.println("\n--- Yearly Report ---");
        int year = getIntInput("Enter year: ");
        
        ReportGenerator.YearlyReport report = financeTracker.getYearlyReport(year);
        System.out.println(report);
        
        // Wait for user to press Enter
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    /**
     * Gets integer input from the user
     * @param prompt The prompt to display
     * @return The entered integer
     */
    private int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    /**
     * Gets double input from the user
     * @param prompt The prompt to display
     * @return The entered double
     */
    private double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    /**
     * Gets string input from the user
     * @param prompt The prompt to display
     * @return The entered string
     */
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    /**
     * Gets date input from the user
     * @param prompt The prompt to display
     * @return The entered date, or null if invalid
     */
    private LocalDate getDateInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        
        if (input.equalsIgnoreCase("today")) {
            return LocalDate.now();
        }
        
        try {
            return LocalDate.parse(input, dateFormatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd or 'today'.");
            return null;
        }
    }
}
