package com.library.model;

/**
 * Book class represents a book in the library management system.
 * This class demonstrates encapsulation with private fields and public getters/setters.
 * It also demonstrates method overloading with multiple constructors.
 * The final keyword is used for the ISBN field to ensure it cannot be changed.
 */
public class Book {
    
    // Private fields for encapsulation
    private String bookId;
    private String title;
    private String author;
    private String category;
    private String publisher;
    private final String isbn;
    private double price;
    private int quantity;
    private int availableQuantity;
    
    /**
     * Default constructor
     */
    public Book() {
        this.isbn = "";
    }
    
    /**
     * Parameterized constructor with all fields
     * @param bookId Unique identifier for the book
     * @param title Title of the book
     * @param author Author of the book
     * @param category Category of the book
     * @param publisher Publisher of the book
     * @param isbn ISBN of the book (final - cannot be changed)
     * @param price Price of the book
     * @param quantity Total quantity of the book
     * @param availableQuantity Available quantity of the book
     */
    public Book(String bookId, String title, String author, String category, 
                String publisher, String isbn, double price, int quantity, int availableQuantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.publisher = publisher;
        this.isbn = isbn;
        this.price = price;
        this.quantity = quantity;
        this.availableQuantity = availableQuantity;
    }
    
    /**
     * Constructor with available quantity equal to total quantity
     * Method overloading - same name, different parameters
     * @param bookId Unique identifier for the book
     * @param title Title of the book
     * @param author Author of the book
     * @param category Category of the book
     * @param publisher Publisher of the book
     * @param isbn ISBN of the book
     * @param price Price of the book
     * @param quantity Total quantity of the book
     */
    public Book(String bookId, String title, String author, String category, 
                String publisher, String isbn, double price, int quantity) {
        this(bookId, title, author, category, publisher, isbn, price, quantity, quantity);
    }
    
    // Getter for bookId
    public String getBookId() {
        return bookId;
    }
    
    // Setter for bookId
    public void setBookId(String bookId) {
        this.bookId = bookId;
    }
    
    // Getter for title
    public String getTitle() {
        return title;
    }
    
    // Setter for title
    public void setTitle(String title) {
        this.title = title;
    }
    
    // Getter for author
    public String getAuthor() {
        return author;
    }
    
    // Setter for author
    public void setAuthor(String author) {
        this.author = author;
    }
    
    // Getter for category
    public String getCategory() {
        return category;
    }
    
    // Setter for category
    public void setCategory(String category) {
        this.category = category;
    }
    
    // Getter for publisher
    public String getPublisher() {
        return publisher;
    }
    
    // Setter for publisher
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    
    // Getter for ISBN (final - no setter)
    public String getIsbn() {
        return isbn;
    }
    
    // Getter for price
    public double getPrice() {
        return price;
    }
    
    // Setter for price
    public void setPrice(double price) {
        this.price = price;
    }
    
    // Getter for quantity
    public int getQuantity() {
        return quantity;
    }
    
    // Setter for quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    // Getter for availableQuantity
    public int getAvailableQuantity() {
        return availableQuantity;
    }
    
    // Setter for availableQuantity
    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
    
    /**
     * Method to display book details in a formatted table
     */
    public void displayBook() {
        System.out.printf("%-12s %-30s %-20s %-15s %-20s %-15s %-10.2f %-8d %-8d%n",
                bookId, title, author, category, publisher, isbn, price, quantity, availableQuantity);
    }
    
    /**
     * Method to issue a book (decrease available quantity)
     * @return true if book was issued successfully, false if not available
     */
    public boolean issue() {
        if (availableQuantity > 0) {
            availableQuantity--;
            return true;
        }
        return false;
    }
    
    /**
     * Method to return a book (increase available quantity)
     * @return true if book was returned successfully, false if exceeds total quantity
     */
    public boolean returnBook() {
        if (availableQuantity < quantity) {
            availableQuantity++;
            return true;
        }
        return false;
    }
    
    /**
     * Returns a string representation of the book for file storage
     * @return CSV format string of book data
     */
    @Override
    public String toString() {
        return bookId + "," + title + "," + author + "," + category + "," + 
               publisher + "," + isbn + "," + price + "," + quantity + "," + availableQuantity;
    }
    
    /**
     * Creates a Book object from a string (for file loading)
     * @param line CSV format string from file
     * @return Book object or null if parsing fails
     */
    public static Book fromString(String line) {
        try {
            String[] parts = line.split(",");
            if (parts.length == 9) {
                return new Book(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4],
                    parts[5],
                    Double.parseDouble(parts[6]),
                    Integer.parseInt(parts[7]),
                    Integer.parseInt(parts[8])
                );
            }
        } catch (NumberFormatException e) {
            System.err.println("Error parsing book data: " + e.getMessage());
        }
        return null;
    }
}
