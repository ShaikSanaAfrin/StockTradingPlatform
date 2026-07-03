
/**
 * Main.java
 * Entry point of the Stock Trading Platform.
 * Displays menu and handles user interaction.
 */
public class Main {

    public static void main(String[] args) {

        // Create User
        User user = new User("Sana", 100000);

        // Create Market
        Market market = new Market();

        int choice;

        do {

            Utils.displayMenu();
            choice = Utils.scanner.nextInt();

            switch (choice) {

                case 1:
                    // View Market
                    market.displayStocks();
                    break;

                case 2:
                    // Buy Stock

                    market.displayStocks();

                    System.out.print("\nEnter Stock Symbol: ");
                    String symbol = Utils.scanner.next();

                    Stock stock = market.getStock(symbol);

                    if (stock == null) {
                        System.out.println("Stock not found!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int quantity = Utils.scanner.nextInt();

                    user.getPortfolio().buyStock(stock, quantity, "");

                    break;

                case 3:
                    

    // Display Market
    market.displayStocks();

    // Ask for Stock Symbol
    System.out.print("\nEnter Stock Symbol: ");
    String sellSymbol = Utils.scanner.next();

    // Search Stock
    Stock sellStock = market.getStock(sellSymbol);

    if (sellStock == null) {
        System.out.println("Stock not found!");
        break;
    }

    // Ask Quantity
    System.out.print("Enter Quantity: ");
    int sellQuantity = Utils.scanner.nextInt();

    // Sell Stock
    user.getPortfolio().sellStock(sellStock, sellQuantity,"");

    break;

                case 4:
                    user.getPortfolio().showPortfolio();
                    break;

                case 5:
                    user.getPortfolio().showTransactions();
                    break;

                case 6:
                    FileManager.savePortfolio(user.getPortfolio());
                    System.out.println("\nReading Saved File...\n");

                 FileManager.loadPortfolio();
                    break;

                case 7:
                    System.out.println("\nThank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 7);

        Utils.scanner.close();
    }
}