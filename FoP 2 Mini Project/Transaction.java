import java.io.File; // Includes the file class
import java.io.FileWriter; // Write text or charcaters to a file
import java.io.IOException; // Read the file and checks for errors
import java.io.PrintWriter; // Used to type formated text and store data types e.g double, String, int
import java.util.ArrayList; // Use information stored in the Array List
import java.util.Scanner; // Get user input

public class Transaction {
    // ArrayList to store transactions
    static ArrayList<String> transactions = new ArrayList<>();

    // Inner class representing a menu item
    static class MenuItem {
        String name; // Name
        double price; // Price
    
    // Take MenuItems both names and prices
    MenuItem(String name, double price) {
        this.name = name; // Name
        this.price = price; // Price
        }
    }

    // Main Method for transaction
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read menu items and prices from file
        ArrayList<MenuItem> menuItems = readMenuItemsFromFile("Inventory.txt");

        // Ask for item choice
        int choice = scanner.nextInt();

        // Validate item choice
        if (choice < 1 || choice > menuItems.size()) {
            System.out.println("Invalid choice.");
            scanner.close();
            return;
        }

        // Get selected item and its price
        String item = menuItems.get(choice - 1).name;
        double price = menuItems.get(choice - 1).price;

        // Ask for payment method
        System.out.println("Payment Method:");
        System.out.println("1. Cash");
        System.out.println("2. Visa Card");
        System.out.println("3. MasterCard");
        System.out.print("Choose payment method: ");
        int paymentChoice = scanner.nextInt();

        // Process payment based on user's choice
        if (paymentChoice == 1) {
            // Cash payment
            System.out.print("Enter the amount tendered: ");
            double amountTendered = scanner.nextDouble();

            // Check if the amount tendered is sufficient
            if (amountTendered < price) {
                System.out.println("Insufficient amount tendered.");
                scanner.close(); // Stop as amount not correct
                return;
            } else {
                double change = amountTendered - price; // Change calculated
                System.out.println("Extra change given: " + change);
                recordTransaction(item, price, amountTendered, change, null); // Record in transaction.txt
            }
        } else if (paymentChoice == 2 || paymentChoice == 3) {
            // Card payment
            String cardType = paymentChoice == 2 ? "Visa" : "MasterCard";
            recordTransaction(item, price, price, 0, cardType); // Record in transaction.txt
        } else {
            System.out.println("Invalid payment method choice.");
            scanner.close(); // If user doesn't select the options
            return;
        }

        // Amount tendered successfully hwen card is selected
        System.out.println("Transaction completed successfully.");
        scanner.close();
    }

    // Method to read menu items from a file and populate an ArrayList
    static ArrayList<MenuItem> readMenuItemsFromFile(String filename) {
        ArrayList<MenuItem> menuItems = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filename))) {
            // Read each line from the file and create MenuItem objects
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(","); // Split the line into parts using comma
                if (parts.length == 2) { // Check if the line contains exactly two parts (name and price)
                    String name = parts[0].trim(); // Spacing 
                    double price = Double.parseDouble(parts[1].trim()); // Extract the price of the menu item and parse it to double
                    // Create a new MenuItem object with the extracted name and price and add it to the menuItems ArrayList
                    menuItems.add(new MenuItem(name, price));
                }
            }
        } catch (IOException e) {
            // Print error message if reading from file fails
            System.err.println("Error reading menu items from file: " + e.getMessage());
        }
        return menuItems;
    }

    // Method to record transaction details
    public static void recordTransaction(String item, double price, double amountTendered, double changeGiven, String cardType) {
        String transactionDetails;
        // Create transaction details string based on payment method
        if (changeGiven > 0) {
            // Change
            transactionDetails = item + ", $" + price + ", Amount Tendered: $" + amountTendered + ", Change Given: $" + changeGiven;
        } else {
            // Card
            transactionDetails = item + ", $" + price + ", Card Type: " + cardType;
        }

        // Write transaction details to file
        try (PrintWriter writer = new PrintWriter(new FileWriter("transaction_file.txt", true))) {
            writer.println(transactionDetails);
        } catch (IOException e) {
            // Print error message if writing to file fails
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}