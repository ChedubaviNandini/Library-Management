package model;

/**
 * Book class represents a book in the library management system.
 * This class demonstrates encapsulation by making fields private and providing public getters and setters.
 */
public class Book {
    // Private fields for encapsulation
    private String bookId;
    private String title;
    private String author;
    private String category;
    private String publisher;
    private double price;
    private int quantity;
    private int available;

    /**
     * Default constructor
     */
    public Book() {
    }

    /**
     * Parameterized constructor
     * @param bookId Unique identifier for the book
     * @param title Title of the book
     * @param author Author of the book
     * @param category Category of the book
     * @param publisher Publisher of the book
     * @param price Price of the book
     * @param quantity Total quantity of the book
     * @param available Available quantity of the book
     */
    public Book(String bookId, String title, String author, String category, 
                String publisher, double price, int quantity, int available) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.publisher = publisher;
        this.price = price;
        this.quantity = quantity;
        this.available = available;
    }

    /**
     * Constructor with initial available quantity equal to total quantity
     * @param bookId Unique identifier for the book
     * @param title Title of the book
     * @param author Author of the book
     * @param category Category of the book
     * @param publisher Publisher of the book
     * @param price Price of the book
     * @param quantity Total quantity of the book
     */
    public Book(String bookId, String title, String author, String category, 
                String publisher, double price, int quantity) {
        this(bookId, title, author, category, publisher, price, quantity, quantity);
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

    // Getter for available
    public int getAvailable() {
        return available;
    }

    // Setter for available
    public void setAvailable(int available) {
        this.available = available;
    }

    /**
     * Method to display book details in a formatted table
     */
    public void displayBook() {
        System.out.printf("%-15s %-30s %-20s %-15s %-20s %-10.2f %-8d %-8d%n",
                bookId, title, author, category, publisher, price, quantity, available);
    }

    /**
     * Method to convert book to string format for file storage
     * @return String representation of book for file storage
     */
    @Override
    public String toString() {
        return bookId + "," + title + "," + author + "," + category + "," + 
               publisher + "," + price + "," + quantity + "," + available;
    }

    /**
     * Method to create Book object from string (for file loading)
     * @param line String line from file
     * @return Book object
     */
    public static Book fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 8) {
            return new Book(
                parts[0],
                parts[1],
                parts[2],
                parts[3],
                parts[4],
                Double.parseDouble(parts[5]),
                Integer.parseInt(parts[6]),
                Integer.parseInt(parts[7])
            );
        }
        return null;
    }
}
