/**
 * Main class to start the Personal Finance Tracker application.
 */
public class Main {
    public static void main(String[] args) {
        boolean useSampleData = true; // Set to true to populate with sample data
        
        FinanceTrackerConsole app = new FinanceTrackerConsole(useSampleData);
        app.start();
    }
}
