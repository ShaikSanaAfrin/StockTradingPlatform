// User.java
// This class represents a user of the stock trading platform.

public class User {

    // ==========================
    // Instance Variables
    // ==========================

    // Username of the user
    private String username;

    // Portfolio of the user
    private Portfolio portfolio;

    // ==========================
    // Constructor
    // ==========================

    public User(String username, double initialBalance) {
        this.username = username;
        this.portfolio = new Portfolio(initialBalance);
    }

    // ==========================
    // Getters
    // ==========================

    public String getUsername() {
        return username;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    // ==========================
    // Setters
    // ==========================

    public void setUsername(String username) {
        this.username = username;
    }

    // ==========================
    // Display User Details
    // ==========================

    @Override
    public String toString() {
        return "==============================\n" +
               "User Name : " + username + "\n" +
               "Cash Balance : Rs" +
               String.format("%.2f", portfolio.getCashBalance()) +
               "\n==============================";
    }
}