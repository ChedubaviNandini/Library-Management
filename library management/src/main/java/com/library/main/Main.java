package com.library.main;

import com.library.service.LibraryService;
import com.library.util.ConsoleHelper;

/**
 * Main class serves as the entry point for the Library Management System.
 * This class demonstrates the main menu and user interaction.
 * It handles exception handling for invalid user inputs and manages the application lifecycle.
 */
public class Main {
    
    private static LibraryService libraryService;
    
    /**
     * Main method - entry point of the application.
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        libraryService = new LibraryService();
        
        ConsoleHelper.printHeader("LIBRARY MANAGEMENT SYSTEM");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            
            try {
                int choice = ConsoleHelper.readMenuChoice("Enter your choice: ", 13);
                
                switch (choice) {
                    case 1:
                        libraryService.addBook();
                        break;
                        
                    case 2:
                        libraryService.displayBooks();
                        break;
                        
                    case 3:
                        libraryService.searchBook();
                        break;
                        
                    case 4:
                        libraryService.updateBook();
                        break;
                        
                    case 5:
                        libraryService.removeBook();
                        break;
                        
                    case 6:
                        libraryService.addMember();
                        break;
                        
                    case 7:
                        libraryService.displayMembers();
                        break;
                        
                    case 8:
                        libraryService.searchMember();
                        break;
                        
                    case 9:
                        libraryService.issueBook();
                        break;
                        
                    case 10:
                        libraryService.returnBook();
                        break;
                        
                    case 11:
                        libraryService.generateReport();
                        break;
                        
                    case 12:
                        libraryService.saveData();
                        break;
                        
                    case 13:
                        running = false;
                        ConsoleHelper.printMessage("Thank you for using Library Management System!");
                        ConsoleHelper.printMessage("Data has been saved automatically.");
                        break;
                        
                    default:
                        ConsoleHelper.printMessage("Invalid choice! Please enter a number between 1 and 13.");
                }
                
            } catch (Exception e) {
                ConsoleHelper.printMessage("An error occurred: " + e.getMessage());
            }
            
            if (running) {
                ConsoleHelper.pause();
            }
        }
        
        ConsoleHelper.closeScanner();
    }
    
    /**
     * Method to display the main menu.
     */
    private static void displayMenu() {
        ConsoleHelper.printSeparator();
        ConsoleHelper.printMessage("              MAIN MENU");
        ConsoleHelper.printSeparator();
        ConsoleHelper.printMessage("1.  Add Book");
        ConsoleHelper.printMessage("2.  Display Books");
        ConsoleHelper.printMessage("3.  Search Book");
        ConsoleHelper.printMessage("4.  Update Book");
        ConsoleHelper.printMessage("5.  Remove Book");
        ConsoleHelper.printMessage("6.  Add Member");
        ConsoleHelper.printMessage("7.  Display Members");
        ConsoleHelper.printMessage("8.  Search Member");
        ConsoleHelper.printMessage("9.  Issue Book");
        ConsoleHelper.printMessage("10. Return Book");
        ConsoleHelper.printMessage("11. Generate Report");
        ConsoleHelper.printMessage("12. Save Data");
        ConsoleHelper.printMessage("13. Exit");
        ConsoleHelper.printSeparator();
    }
}
