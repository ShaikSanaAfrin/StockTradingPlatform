import java.util.Scanner;

public class Utils {

    // Scanner object to take user input
    public static Scanner scanner = new Scanner(System.in);

    // Method to display the main menu
    public static void displayMenu() {

        System.out.println("\n====================================");
        System.out.println("      STOCK TRADING PLATFORM");
        System.out.println("====================================");
        System.out.println("1. View Market");
        System.out.println("2. Buy Stock");
        System.out.println("3. Sell Stock");
        System.out.println("4. View Portfolio");
        System.out.println("5. View Transaction History");
        System.out.println("6. Save Portfolio");
        System.out.println("7. Exit");
        System.out.println("====================================");

        System.out.print("Enter your choice: ");
    }
}