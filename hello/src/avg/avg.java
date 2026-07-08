package avg;

import java.util.Scanner;

public class avg {

    public static void main(String[] args) {
        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        while (true) { // Outer loop to repeat the entire process
            double sum = 0; // To store the sum of the numbers
            int count = 0;  // To count how many numbers are entered
            StringBuilder formula = new StringBuilder(); // To build the formula string
            
            System.out.println("Input numbers to calculate the average.\n"
                    + "Press Enter (without typing anything) to finish entering numbers or type 'exit' to quit the program.\n");

            while (true) { // Inner loop to collect numbers
                System.out.print("> ");
                String input = scanner.nextLine(); // Read the input as a string

                if (input.isEmpty()) { // If the user presses Enter without typing anything
                    break; // Exit the inner loop
                }

                try {
                    double number = Double.parseDouble(input); // Try to parse the input as a number
                    sum += number;
                    count++;

                    // Append the number to the formula
                    if (count > 1) {
                        formula.append(" + ");
                    }
                    formula.append(number);

                    System.out.println("[Numbers cached: " + formula + "]");
                    System.out.print("Press Enter to finish or input another number: \n");

                } catch (NumberFormatException e) {
                    if (input.equalsIgnoreCase("exit")) { // Check if the user types "exit"
                        System.out.println("Exiting the program. Goodbye!");
                        scanner.close();
                        return; // Exit the program
                    } else {
                        System.out.println("Invalid input. Please enter a valid number or press Enter to finish.");
                    }
                }
            }

            // Calculate the average
            if (count > 0) {
                double average = sum / count;

                // Print the formula and results
                System.out.println("\nFormula: (" + formula + ") / " + count);
                System.out.println("The average is: " + average + "\n\n");
            } else {
                System.out.println("You did not input any numbers.\n");
            }

            // The program will now automatically loop again without waiting for user input.
        }

        // Close the scanner
        // scanner.close(); // This will never be reached, as the program loops indefinitely
    }
}