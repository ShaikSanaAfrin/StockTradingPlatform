import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private Stock stock;
    private int quantity;
    private double price;
    private String date;

    // Constructor
    public Transaction(String type, Stock stock, int quantity, double price) {

        this.type = type;
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;

        // Automatically store current date and time
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.date = LocalDateTime.now().format(formatter);
    }

    // Getters
    public String getType() {
        return type;
    }

    public Stock getStock() {
        return stock;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {

        return "Type      : " + type +
                "\nStock     : " + stock.getStockSymbol() +
                "\nCompany   : " + stock.getCompanyName() +
                "\nQuantity  : " + quantity +
                "\nPrice     : Rs. " + String.format("%.2f", price) +
                "\nTotal     : Rs. " + String.format("%.2f", quantity * price) +
                "\nDate      : " + date;
    }
}