import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Generates financial reports based on transaction data.
 */
public class ReportGenerator {
    
    /**
     * Generates a monthly summary report for the specified month and year
     * @param transactions List of all transactions
     * @param month The month for the report
     * @param year The year for the report
     * @return A report containing income, expenses, balance, and category breakdowns
     */
    public MonthlyReport generateMonthlyReport(List<Transaction> transactions, Month month, int year) {
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.plusMonths(1).minusDays(1);
        
        // Filter transactions for the specified month
        List<Transaction> monthTransactions = transactions.stream()
                .filter(t -> !t.getDate().isBefore(startDate) && !t.getDate().isAfter(endDate))
                .collect(Collectors.toList());
        
        // Calculate total income
        double totalIncome = monthTransactions.stream()
                .filter(t -> t.getType() == Transaction.TransactionType.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();
        
        // Calculate total expenses
        double totalExpenses = monthTransactions.stream()
                .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();
        
        // Calculate category breakdown
        Map<String, Double> categoryExpenses = new HashMap<>();
        for (Transaction t : monthTransactions) {
            if (t.getType() == Transaction.TransactionType.EXPENSE) {
                String category = t.getCategory();
                double currentAmount = categoryExpenses.getOrDefault(category, 0.0);
                categoryExpenses.put(category, currentAmount + t.getAmount());
            }
        }
        
        // Create and return the report
        MonthlyReport report = new MonthlyReport(month, year);
        report.setTotalIncome(totalIncome);
        report.setTotalExpenses(totalExpenses);
        report.setCategoryExpenses(categoryExpenses);
        
        return report;
    }
    
    /**
     * Generates a yearly summary report for the specified year
     * @param transactions List of all transactions
     * @param year The year for the report
     * @return A report containing yearly totals and monthly breakdowns
     */
    public YearlyReport generateYearlyReport(List<Transaction> transactions, int year) {
        LocalDate startDate = LocalDate.of(year, 1, 1);
        LocalDate endDate = LocalDate.of(year, 12, 31);
        
        // Filter transactions for the specified year
        List<Transaction> yearTransactions = transactions.stream()
                .filter(t -> !t.getDate().isBefore(startDate) && !t.getDate().isAfter(endDate))
                .collect(Collectors.toList());
        
        // Calculate total income and expenses for the year
        double yearlyIncome = yearTransactions.stream()
                .filter(t -> t.getType() == Transaction.TransactionType.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();
        
        double yearlyExpenses = yearTransactions.stream()
                .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();
        
        // Calculate monthly breakdowns
        Map<Month, Double> monthlyIncome = new HashMap<>();
        Map<Month, Double> monthlyExpenses = new HashMap<>();
        Map<String, Double> categoryExpenses = new HashMap<>();
        
        for (Transaction t : yearTransactions) {
            Month month = t.getDate().getMonth();
            
            if (t.getType() == Transaction.TransactionType.INCOME) {
                double currentAmount = monthlyIncome.getOrDefault(month, 0.0);
                monthlyIncome.put(month, currentAmount + t.getAmount());
            } else {
                double currentAmount = monthlyExpenses.getOrDefault(month, 0.0);
                monthlyExpenses.put(month, currentAmount + t.getAmount());
                
                // Also track category expenses
                String category = t.getCategory();
                double currentCatAmount = categoryExpenses.getOrDefault(category, 0.0);
                categoryExpenses.put(category, currentCatAmount + t.getAmount());
            }
        }
        
        // Create and return the report
        YearlyReport report = new YearlyReport(year);
        report.setYearlyIncome(yearlyIncome);
        report.setYearlyExpenses(yearlyExpenses);
        report.setMonthlyIncome(monthlyIncome);
        report.setMonthlyExpenses(monthlyExpenses);
        report.setCategoryExpenses(categoryExpenses);
        
        return report;
    }
    
    // Inner class for monthly report data
    public static class MonthlyReport {
        private Month month;
        private int year;
        private double totalIncome;
        private double totalExpenses;
        private Map<String, Double> categoryExpenses;
        
        public MonthlyReport(Month month, int year) {
            this.month = month;
            this.year = year;
            this.categoryExpenses = new HashMap<>();
        }
        
        // Getters and setters
        public Month getMonth() {
            return month;
        }
        
        public int getYear() {
            return year;
        }
        
        public double getTotalIncome() {
            return totalIncome;
        }
        
        public void setTotalIncome(double totalIncome) {
            this.totalIncome = totalIncome;
        }
        
        public double getTotalExpenses() {
            return totalExpenses;
        }
        
        public void setTotalExpenses(double totalExpenses) {
            this.totalExpenses = totalExpenses;
        }
        
        public double getBalance() {
            return totalIncome - totalExpenses;
        }
        
        public Map<String, Double> getCategoryExpenses() {
            return categoryExpenses;
        }
        
        public void setCategoryExpenses(Map<String, Double> categoryExpenses) {
            this.categoryExpenses = categoryExpenses;
        }
        
        @Override
        public String toString() {
            StringBuilder report = new StringBuilder();
            report.append(String.format("===== Monthly Report: %s %d =====\n", month, year));
            report.append(String.format("Total Income: $%.2f\n", totalIncome));
            report.append(String.format("Total Expenses: $%.2f\n", totalExpenses));
            report.append(String.format("Balance: $%.2f\n", getBalance()));
            report.append("\nExpenses by Category:\n");
            
            for (Map.Entry<String, Double> entry : categoryExpenses.entrySet()) {
                report.append(String.format("- %s: $%.2f\n", entry.getKey(), entry.getValue()));
            }
            
            return report.toString();
        }
    }
    
    // Inner class for yearly report data
    public static class YearlyReport {
        private int year;
        private double yearlyIncome;
        private double yearlyExpenses;
        private Map<Month, Double> monthlyIncome;
        private Map<Month, Double> monthlyExpenses;
        private Map<String, Double> categoryExpenses;
        
        public YearlyReport(int year) {
            this.year = year;
            this.monthlyIncome = new HashMap<>();
            this.monthlyExpenses = new HashMap<>();
            this.categoryExpenses = new HashMap<>();
        }
        
        // Getters and setters
        public int getYear() {
            return year;
        }
        
        public double getYearlyIncome() {
            return yearlyIncome;
        }
        
        public void setYearlyIncome(double yearlyIncome) {
            this.yearlyIncome = yearlyIncome;
        }
        
        public double getYearlyExpenses() {
            return yearlyExpenses;
        }
        
        public void setYearlyExpenses(double yearlyExpenses) {
            this.yearlyExpenses = yearlyExpenses;
        }
        
        public double getYearlyBalance() {
            return yearlyIncome - yearlyExpenses;
        }
        
        public Map<Month, Double> getMonthlyIncome() {
            return monthlyIncome;
        }
        
        public void setMonthlyIncome(Map<Month, Double> monthlyIncome) {
            this.monthlyIncome = monthlyIncome;
        }
        
        public Map<Month, Double> getMonthlyExpenses() {
            return monthlyExpenses;
        }
        
        public void setMonthlyExpenses(Map<Month, Double> monthlyExpenses) {
            this.monthlyExpenses = monthlyExpenses;
        }
        
        public Map<String, Double> getCategoryExpenses() {
            return categoryExpenses;
        }
        
        public void setCategoryExpenses(Map<String, Double> categoryExpenses) {
            this.categoryExpenses = categoryExpenses;
        }
        
        @Override
        public String toString() {
            StringBuilder report = new StringBuilder();
            report.append(String.format("===== Yearly Report: %d =====\n", year));
            report.append(String.format("Total Income: $%.2f\n", yearlyIncome));
            report.append(String.format("Total Expenses: $%.2f\n", yearlyExpenses));
            report.append(String.format("Balance: $%.2f\n", getYearlyBalance()));
            
            report.append("\nMonthly Breakdown:\n");
            for (Month month : Month.values()) {
                double income = monthlyIncome.getOrDefault(month, 0.0);
                double expenses = monthlyExpenses.getOrDefault(month, 0.0);
                double balance = income - expenses;
                
                report.append(String.format("- %s: Income: $%.2f, Expenses: $%.2f, Balance: $%.2f\n", 
                        month, income, expenses, balance));
            }
            
            report.append("\nExpenses by Category:\n");
            for (Map.Entry<String, Double> entry : categoryExpenses.entrySet()) {
                report.append(String.format("- %s: $%.2f\n", entry.getKey(), entry.getValue()));
            }
            
            return report.toString();
        }
    }
}
