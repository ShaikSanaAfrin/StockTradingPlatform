/**
 * Portfolio.java
 * Manages user's cash balance,
 * owned stocks and transaction history.
 */
import java.util.ArrayList;
import java.util.HashMap;

public class Portfolio {

    private double cashBalance;
    private HashMap<String, Integer> ownedStocks;
    private ArrayList<Transaction> transactionHistory;

    // Constructor
    public Portfolio(double initialBalance) {
        this.cashBalance = initialBalance;
        this.ownedStocks = new HashMap<>();
        this.transactionHistory = new ArrayList<>();
    }

    // Getter
    public double getCashBalance() {
        return cashBalance;
    }

    // Buy Stock
    public void buyStock(Stock stock, int quantity, String date) {

        double totalCost = stock.getPrice() * quantity;

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (cashBalance < totalCost) {
            System.out.println("Insufficient Balance!");
            return;
        }

        cashBalance -= totalCost;

        ownedStocks.put(
                stock.getStockSymbol(),
                ownedStocks.getOrDefault(stock.getStockSymbol(), 0) + quantity
        );

        transactionHistory.add(
                new Transaction("BUY", stock, quantity, stock.getPrice()));

        System.out.println("\nStock purchased successfully!");
    }

    // Sell Stock
    public void sellStock(Stock stock, int quantity, String date) {

        String symbol = stock.getStockSymbol();

        if (!ownedStocks.containsKey(symbol)) {
            System.out.println("You do not own this stock.");
            return;
        }

        if (ownedStocks.get(symbol) < quantity) {
            System.out.println("Not enough shares.");
            return;
        }

        cashBalance += stock.getPrice() * quantity;

        ownedStocks.put(symbol, ownedStocks.get(symbol) - quantity);

        if (ownedStocks.get(symbol) == 0) {
            ownedStocks.remove(symbol);
        }

        transactionHistory.add(
                new Transaction("SELL", stock, quantity, stock.getPrice()));

        System.out.println("\nStock sold successfully!");
    }

    // Portfolio
    public void showPortfolio() {

        System.out.println("\n==========================================");
        System.out.println("             MY PORTFOLIO");
        System.out.println("==========================================");

        System.out.printf("Cash Balance          : Rs. %.2f%n", cashBalance);
        System.out.println("Different Stocks      : " + ownedStocks.size());

        int totalShares = 0;

        if (ownedStocks.isEmpty()) {

            System.out.println("\nNo Stocks Owned.");

        } else {

            System.out.println("\n------------------------------------------");
            System.out.printf("%-15s %-15s%n", "Stock", "Quantity");
            System.out.println("------------------------------------------");

            for (String symbol : ownedStocks.keySet()) {

                int quantity = ownedStocks.get(symbol);

                totalShares += quantity;

                System.out.printf("%-15s %-15d%n", symbol, quantity);
            }

            System.out.println("------------------------------------------");
            System.out.println("Total Shares Owned   : " + totalShares);
        }

        System.out.println("==========================================");
    }

    // Transaction History
    public void showTransactions() {

        System.out.println("\n==========================================");
        System.out.println("         TRANSACTION HISTORY");
        System.out.println("==========================================");

        if (transactionHistory.isEmpty()) {

            System.out.println("No transactions available.");

        } else {

            int count = 1;

            for (Transaction transaction : transactionHistory) {

                System.out.println("Transaction #" + count);
                System.out.println("------------------------------------------");
                System.out.println("Type      : " + transaction.getType());
                System.out.println("Stock     : " + transaction.getStock().getStockSymbol());
                System.out.println("Company   : " + transaction.getStock().getCompanyName());
                System.out.println("Quantity  : " + transaction.getQuantity());
                System.out.printf("Price     : Rs. %.2f%n", transaction.getPrice());
                System.out.printf("Total     : Rs. %.2f%n",
                        transaction.getPrice() * transaction.getQuantity());
                System.out.println("Date      : " + transaction.getDate());
                System.out.println("------------------------------------------");

                count++;
            }
        }

        System.out.println("==========================================");
    }
}