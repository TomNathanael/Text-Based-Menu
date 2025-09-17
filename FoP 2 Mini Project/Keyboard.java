//Import the scanner for user input
import java.util.Scanner;

// Define a class named Keyboard
class Keyboard {
    private Scanner in; // Declare a private Scanner object

    // Constructor to initialize the Scanner object
    Keyboard() {
        in = new Scanner(System.in); // Initialize the Scanner to read input from the console
    }

    // Method to read an integer from the user with error handling
    public int readInteger(String promptMsg, String errorMsg) {
        int num = 0; // Initialize a variable to store the integer input
        String stringInput; // Declare a string variable to store user input
        boolean valid = false; // Boolean to track if input is valid

        // Keep prompting the user until valid input is provided
        while (valid == false) {
            // Prompt the user with a message
            System.out.print(promptMsg);
            // Read input from the keyboard
            stringInput = in.nextLine();

            // Try to convert the string input to an integer
            try {
                num = Integer.parseInt(stringInput); // Convert string to integer
                valid = true; // Set valid to true if conversion is successful
            } catch (NumberFormatException e) { // Catch block for handling invalid input
                System.out.println(errorMsg); // Display error message if input is not a valid integer
            }
        }
        return num; // Return the validated integer
    }

    // Method to read an integer within a specified range with error handling
    public int readInteger(String promptMsg, String errorMsg, int low, int high) {
        int num = 0; // Initialize a variable to store the integer input
        String stringInput; // Declare a string variable to store user input
        boolean valid = false; // Boolean flag to track if input is valid

        // Keep prompting the user until valid input is provided
        while (valid == false) {
            // Prompt the user with a message
            System.out.print(promptMsg);
            // Read input from the keyboard
            stringInput = in.nextLine();

            // Try to convert the string input to an integer and check if it falls within the specified range
            try {
                num = Integer.parseInt(stringInput); // Convert string to integer
                if (num >= low && num <= high) { // Check if input is within the specified range
                    valid = true; // Set valid flag to true if input is within range
                } else {
                    System.out.println(errorMsg); // Display error message if input is outside the specified range
                }
            } catch (NumberFormatException e) { // Catch block for handling invalid input
                System.out.println(errorMsg); // Display error message if input is not a valid integer
            }
        }
        return num; // Return the validated integer
    }
}
