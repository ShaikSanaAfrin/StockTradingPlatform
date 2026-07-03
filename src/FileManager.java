import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileManager {

    // Save Portfolio
    public static void savePortfolio(Portfolio portfolio) {

        try {

            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("data/portfolio.txt"));

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

            writer.write("====================================");
            writer.newLine();
            writer.write("      STOCK TRADING PLATFORM");
            writer.newLine();
            writer.write("====================================");
            writer.newLine();
            writer.newLine();

            writer.write("Saved On : "
                    + LocalDateTime.now().format(formatter));
            writer.newLine();
            writer.newLine();

            writer.write("Cash Balance : Rs. "
                    + String.format("%.2f", portfolio.getCashBalance()));

            writer.newLine();
            writer.write("------------------------------------");
            writer.newLine();

            writer.close();

            System.out.println("\nPortfolio saved successfully!");

        } catch (IOException e) {

            System.out.println("Error while saving portfolio.");

        }

    }

    // Load Portfolio
    public static void loadPortfolio() {

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("data/portfolio.txt"));

            String line;

            System.out.println("\n========= SAVED PORTFOLIO =========");

            while ((line = reader.readLine()) != null) {

                System.out.println(line);

            }

            reader.close();

        } catch (IOException e) {

            System.out.println("No saved portfolio found.");

        }

    }

}