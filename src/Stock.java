// Stock.java
// This class represents a stock in the stock market.
/**
 * Stock.java
 * Represents a stock available in the market.
 * Stores stock symbol, company name and current price.
 */

public class Stock {

    // ==========================
    // Instance Variables
    // ==========================

    // Stock symbol (e.g., AAPL, TSLA)
    private String stockSymbol;

    // Company name (e.g., Apple Inc.)
    private String companyName;

    // Current stock price
    private double price;

    // ==========================
    // Constructor
    // ==========================

    // Constructor initializes a Stock object
    public Stock(String stockSymbol, String companyName, double price) {
        this.stockSymbol = stockSymbol;
        this.companyName = companyName;
        this.price = price;
    }

    // ==========================
    // Getters
    // ==========================

    // Returns the stock symbol
    public String getStockSymbol() {
        return stockSymbol;
    }

    // Returns the company name
    public String getCompanyName() {
        return companyName;
    }

    // Returns the current stock price
    public double getPrice() {
        return price;
    }

    // ==========================
    // Setters
    // ==========================

    // Updates the stock symbol
    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    // Updates the company name
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    // Updates the stock price
    public void setPrice(double price) {
        this.price = price;
    }

    // ==========================
    // Display Stock Details
    // ==========================

    @Override
    public String toString() {
        return "==============================\n" +
               "Stock Symbol : " + stockSymbol + "\n" +
               "Company Name : " + companyName + "\n" +
               "Current Price: Rs" + String.format("%.2f", price) + "\n" +
               "==============================";
    }
}