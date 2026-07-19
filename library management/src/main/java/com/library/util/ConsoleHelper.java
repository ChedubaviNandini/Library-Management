package com.library.util;

import java.util.Scanner;

/**
 * ConsoleHelper class provides utility methods for console input/output operations.
 * This class encapsulates Scanner operations and provides user-friendly console interaction methods.
 * It demonstrates the use of static methods for utility functions.
 */
public class ConsoleHelper {
    
    private static final Scanner scanner = new Scanner(System.in);
    
    /**
     * Reads a string input from the user.
     * @param prompt The prompt to display to the user
     * @return The user's input
     */
    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    /**
     * Reads an integer input from the user with validation.
     * @param prompt The prompt to display to the user
     * @return The validated integer input
     */
    public static int readInt(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isValidInteger(input)) {
                return Integer.parseInt(input);
            }
            System.out.println("Invalid input! Please enter a valid integer.");
        }
    }
    
    /**
     * Reads a double input from the user with validation.
     * @param prompt The prompt to display to the user
     * @return The validated double input
     */
    public static double readDouble(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isValidDouble(input)) {
                return Double.parseDouble(input);
            }
            System.out.println("Invalid input! Please enter a valid number.");
        }
    }
    
    /**
     * Reads a validated book ID from the user.
     * @param prompt The prompt to display to the user
     * @return The validated book ID
     */
    public static String readBookId(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isValidBookId(input)) {
                return input;
            }
            System.out.println("Invalid Book ID! Must be alphanumeric (no spaces or special characters).");
        }
    }
    
    /**
     * Reads a validated member ID from the user.
     * @param prompt The prompt to display to the user
     * @return The validated member ID
     */
    public static String readMemberId(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isValidMemberId(input)) {
                return input;
            }
            System.out.println("Invalid Member ID! Must be alphanumeric (no spaces or special characters).");
        }
    }
    
    /**
     * Reads a validated phone number from the user.
     * @param prompt The prompt to display to the user
     * @return The validated phone number
     */
    public static String readPhone(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isValidPhone(input)) {
                return input;
            }
            System.out.println("Invalid phone number! Must be exactly 10 digits.");
        }
    }
    
    /**
     * Reads a validated email from the user.
     * @param prompt The prompt to display to the user
     * @return The validated email
     */
    public static String readEmail(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isValidEmail(input)) {
                return input;
            }
            System.out.println("Invalid email format! Please enter a valid email address.");
        }
    }
    
    /**
     * Reads a validated price from the user.
     * @param prompt The prompt to display to the user
     * @return The validated price
     */
    public static double readPrice(String prompt) {
        while (true) {
            double price = readDouble(prompt);
            if (InputValidator.isValidPrice(price)) {
                return price;
            }
            System.out.println("Invalid price! Price must be positive.");
        }
    }
    
    /**
     * Reads a validated quantity from the user.
     * @param prompt The prompt to display to the user
     * @return The validated quantity
     */
    public static int readQuantity(String prompt) {
        while (true) {
            int quantity = readInt(prompt);
            if (InputValidator.isValidQuantity(quantity)) {
                return quantity;
            }
            System.out.println("Invalid quantity! Quantity cannot be negative.");
        }
    }
    
    /**
     * Reads a validated menu choice from the user.
     * @param prompt The prompt to display to the user
     * @param maxChoice The maximum valid choice
     * @return The validated menu choice
     */
    public static int readMenuChoice(String prompt, int maxChoice) {
        while (true) {
            int choice = readInt(prompt);
            if (choice >= 1 && choice <= maxChoice) {
                return choice;
            }
            System.out.println("Invalid choice! Please enter a number between 1 and " + maxChoice + ".");
        }
    }
    
    /**
     * Reads a non-empty string from the user.
     * @param prompt The prompt to display to the user
     * @return The non-empty string
     */
    public static String readNonEmptyString(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isNotEmpty(input)) {
                return input;
            }
            System.out.println("Input cannot be empty! Please try again.");
        }
    }
    
    /**
     * Displays a message to the user.
     * @param message The message to display
     */
    public static void printMessage(String message) {
        System.out.println(message);
    }
    
    /**
     * Displays a formatted message to the user.
     * @param format The format string
     * @param args The arguments for the format string
     */
    public static void printf(String format, Object... args) {
        System.out.printf(format, args);
    }
    
    /**
     * Displays a separator line.
     */
    public static void printSeparator() {
        System.out.println("==============================================");
    }
    
    /**
     * Displays a header.
     * @param title The title of the header
     */
    public static void printHeader(String title) {
        printSeparator();
        System.out.println("    " + title);
        printSeparator();
    }
    
    /**
     * Pauses execution until the user presses Enter.
     */
    public static void pause() {
        System.out.println("\nPress Enter to continue...");
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }
    
    /**
     * Clears the console screen (platform-dependent).
     */
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // If clearing fails, just print newlines
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    /**
     * Closes the scanner.
     * Should be called when the application is shutting down.
     */
    public static void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
