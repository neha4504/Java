import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Handles reading and writing transaction and budget data to files.
 */
public class FileManager {
    private static final String TRANSACTIONS_FILE = "data/transactions.csv";
    private static final String BUDGETS_FILE = "data/budgets.csv";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    /**
     * Saves a list of transactions to a CSV file
     * @param transactions The list of transactions to save
     * @throws IOException If there's an error writing to the file
     */
    public void saveTransactions(List<Transaction> transactions) throws IOException {
        File file = new File(TRANSACTIONS_FILE);
        file.getParentFile().mkdirs(); // Create directories if they don't exist
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            // Write header
            writer.println("amount,date,category,description,type");
            
            // Write transactions
            for (Transaction transaction : transactions) {
                writer.println(transaction.toCsvString());
            }
        }
    }
    
    /**
     * Loads transactions from the CSV file
     * @return List of transactions read from the file
     * @throws IOException If there's an error reading the file
     */
    public List<Transaction> loadTransactions() throws IOException {
        List<Transaction> transactions = new ArrayList<>();
        File file = new File(TRANSACTIONS_FILE);
        
        // If file doesn't exist, return empty list
        if (!file.exists()) {
            return transactions;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            // Skip header line
            String line = reader.readLine();
            
            // Read transactions
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    double amount = Double.parseDouble(parts[0]);
                    LocalDate date = LocalDate.parse(parts[1], DATE_FORMATTER);
                    String category = parts[2];
                    String description = parts[3];
                    Transaction.TransactionType type = Transaction.TransactionType.valueOf(parts[4]);
                    
                    transactions.add(new Transaction(amount, date, category, description, type));
                }
            }
        }
        
        return transactions;
    }
    
    /**
     * Saves budget allocations to a CSV file
     * @param budgets Map of category names to budget amounts
     * @throws IOException If there's an error writing to the file
     */
    public void saveBudgets(Map<String, Double> budgets) throws IOException {
        File file = new File(BUDGETS_FILE);
        file.getParentFile().mkdirs(); // Create directories if they don't exist
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            // Write header
            writer.println("category,amount");
            
            // Write budget entries
            for (Map.Entry<String, Double> entry : budgets.entrySet()) {
                writer.printf("%s,%f%n", entry.getKey(), entry.getValue());
            }
        }
    }
    
    /**
     * Loads budget allocations from the CSV file
     * @return Map of category names to budget amounts
     * @throws IOException If there's an error reading the file
     */
    public Map<String, Double> loadBudgets() throws IOException {
        Map<String, Double> budgets = new HashMap<>();
        File file = new File(BUDGETS_FILE);
        
        // If file doesn't exist, return empty map
        if (!file.exists()) {
            return budgets;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            // Skip header line
            String line = reader.readLine();
            
            // Read budget entries
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String category = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    budgets.put(category, amount);
                }
            }
        }
        
        return budgets;
    }
}
