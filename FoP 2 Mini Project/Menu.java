// Used for user input
import java.util.Scanner;
// Used to read the products along with the prices
import java.util.ArrayList;
import java.io.*;

// Menu class to display menu, handle transactions, and read inventory file
public class Menu {

    public static void displayMenu(ArrayList<MenuItem> items) {
        // Method to display the menu layout
        System.out.println("Coffee Shop - M E N U");
        System.out.println("|~~~~~~~~~~~~~~~~~~~~|");

        // Loop through each item and display its name and price
        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            System.out.printf("%d. %-10s \t %.2f\n", i + 1, item.getName(), item.getPrice()); // Spacing the menu 
        }
        // Display the exit option at the end
        System.out.printf("%d. Exit\n", items.size() + 1);
        System.out.println("|~~~~~~~~~~~~~~~~~~~~|");
    }

    // Method to complete a transaction based on user's choice
    public static void completeTransaction(int choice, ArrayList<MenuItem> items, Scanner scanner) {
        MenuItem item = items.get(choice - 1); // -1 because it isn't including the exit 
        System.out.printf("Here's your %s Worth $%.2f\n", item.getName(), item.getPrice()); // Print the coffee along with its price

        // Ask for payment method with three options
        System.out.println("Payment Options: ");
        System.out.println("1. Cash");
        System.out.println("2. MasterCard");
        System.out.println("3. Visa Card");
        System.out.print("Select a Payment Option: ");
        // Ask for user input to select which type of payment 
        int paymentChoice = scanner.nextInt();

        // User choice for Payment 
        String paymentMethod;

        // Check the selected payment option
        if (paymentChoice == 1) { // 1st choice is 1 this is the cash option
            paymentMethod = "Cash";
            // Cash payment
            System.out.print("Enter the amount tendered: ");
            double amountTendered = scanner.nextDouble(); // For decimal e.g 0.00

            // Check if the amount tendered is sufficient
            if (amountTendered < item.getPrice()) { // Look at price, see if the amount is less
                System.out.println("Insufficient amount tendered.");
                return; // Exit the method if payment is insufficient
            } else {
                double change = amountTendered - item.getPrice(); // If money in more receive change
                System.out.println("Extra change given: $" + change);
            }
            
            // User selects card, two options available
        } else if (paymentChoice == 2 || paymentChoice == 3) { // 2nd choice is 2 and 3rd choice is 3 they're the card options
            // Set payment method based on choice
            paymentMethod = paymentChoice == 2 ? "Visa Card" : "MasterCard";
            // Card payment
            System.out.println("Payment of $" + item.getPrice() + " processed using " + paymentMethod + "."); // Get item price, process through with card
            // You can perform additional card processing here
        } else {
            System.out.println("Invalid Payment, Please Try Again.");
            return; // Exit the method if payment choice is invalid
        }

        // Record the transaction
        recordTransaction(item.getName(), item.getPrice(), paymentMethod);
    }

    // Method to record transaction details
    public static void recordTransaction(String item, double price, String paymentMethod) {
        String transactionDetails = item + ", $" + price + ", " + paymentMethod; // Get information on what they ordered
        try (PrintWriter writer = new PrintWriter(new FileWriter("transaction.txt", true))) { // Print transaction.txt
            writer.println(transactionDetails); // Write transaction details to file
        } catch (IOException e) { // Read file transaction.txt checking for errors
            System.out.println("Error writing to the file: " + e.getMessage());
        }
    }

    // Method to read inventory data from a file and populate menu items
    public static void readInventoryFile(String fileName, ArrayList<MenuItem> items) {
        try {
            FileReader fr = new FileReader(fileName); // Read files
            BufferedReader br = new BufferedReader(fr); // This BufferedReader used to read from the FileReader
            String line; // Declare a variable to store each line read from the file

            // Read each line from the file and create MenuItem objects
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split(","); // Split using comma
                String name = tokens[0]; // Tokens used for spliting e.g a comma
                double price = Double.parseDouble(tokens[1]);
                items.add(new MenuItem(name, price));
            }
            br.close();
        } catch (IOException e) { // Read file Inventory.txt
            System.out.println("Error - Cannot read from this " + fileName);
        }
    }

    // Main method to run the program
    public static void main(String[] args) {
        // User choice
        int choice; // int because they'll choose number value, Variable to store user's choice

        // ArrayList to store menu items
        ArrayList<MenuItem> menuItems = new ArrayList<MenuItem>();

        // Read inventory data from file and populate menuItems
        readInventoryFile("Inventory.txt", menuItems);

        // Set the exit option
        int EXIT = menuItems.size() + 1;

        // Create a keyboard object for input validation
        Keyboard key = new Keyboard();

        // Display the menu
        displayMenu(menuItems);

        // Get user's choice
        Scanner in = new Scanner(System.in);
        choice = key.readInteger("Enter Coffee: ", "Error: Invalid Entry.", 1, EXIT);

        // Menu loop
        while (choice != EXIT) {
            // Complete the transaction based on user's choice
            completeTransaction(choice, menuItems, in);

            // Display the menu again
            displayMenu(menuItems);

            // Get user's choice again
            choice = key.readInteger("Enter Coffee: ", "Error: Invalid Entry.", 1, EXIT);
        }
        // Close the Scanner object
        in.close();

        // Exit Message when exit option is clicked
        System.out.println("Goodbye! Thank you for visiting, Please Come back!");
    }
}