package carrentalsystem;

import java.util.Scanner;

/**
 * Utility class for validating and reading user input.
 * 
 * @author CarRentalSystem
 * @version 1.0
 */
public class InputValidator {
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Reads a non-empty string from the user.
     * 
     * @param prompt The prompt to display
     * @return The input string
     */
    public static String readString(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("❌ Input cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }
    
    /**
     * Reads a positive integer from the user.
     * 
     * @param prompt The prompt to display
     * @return The input integer
     */
    public static int readPositiveInt(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("❌ Please enter a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }
    
    /**
     * Reads a positive double from the user.
     * 
     * @param prompt The prompt to display
     * @return The input double
     */
    public static double readPositiveDouble(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("❌ Please enter a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }
    
    /**
     * Reads an integer within a specified range.
     * 
     * @param prompt The prompt to display
     * @param min Minimum value (inclusive)
     * @param max Maximum value (inclusive)
     * @return The input integer
     */
    public static int readIntInRange(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.printf("❌ Please enter a number between %d and %d.%n", min, max);
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }
    
    /**
     * Reads a yes/no response from the user.
     * 
     * @param prompt The prompt to display
     * @return true for yes, false for no
     */
    public static boolean readYesNo(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt + " (y/n): ");
            input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                System.out.println("❌ Please enter 'y' for yes or 'n' for no.");
            }
        }
    }
    
    /**
     * Pauses execution and waits for user to press Enter.
     */
    public static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}

