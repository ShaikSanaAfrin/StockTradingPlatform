import java.util.ArrayList;
import java.util.Random;

public class Market {

    // List to store all available stocks
    private ArrayList<Stock> stocks;

    // Random object
    private Random random;

    // Constructor
    public Market() {

        stocks = new ArrayList<>();
        random = new Random();

        // Default Stocks
        stocks.add(new Stock("AAPL", "Apple Inc.", 170.50));
        stocks.add(new Stock("GOOGL", "Google LLC", 145.75));
        stocks.add(new Stock("TSLA", "Tesla Inc.", 250.00));
        stocks.add(new Stock("AMZN", "Amazon", 180.25));
        stocks.add(new Stock("MSFT", "Microsoft", 320.80));
    }

    // Display Market
    public void displayStocks() {

        // Update prices before displaying
        updatePrices();

        System.out.println("\n========== STOCK MARKET ==========");

        System.out.printf("%-10s %-20s %-10s%n",
                "Symbol", "Company", "Price");

        System.out.println("-----------------------------------------------");

        for (Stock stock : stocks) {

            System.out.printf("%-10s %-20s Rs. %.2f%n",
                    stock.getStockSymbol(),
                    stock.getCompanyName(),
                    stock.getPrice());
        }
    }

    // Search Stock
    public Stock getStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getStockSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }

        }

        return null;
    }

    // Random Price Update
    public void updatePrices() {

        for (Stock stock : stocks) {

            // Random change between -10 and +10
            double change = (random.nextDouble() * 20) - 10;

            double newPrice = stock.getPrice() + change;

            // Prevent negative prices
            if (newPrice < 50) {
                newPrice = 50;
            }

            stock.setPrice(newPrice);
        }
    }

}