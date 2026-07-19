package service;

import model.Book;
import model.Member;
import model.Librarian;
import util.InputValidator;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Library class manages the library operations including book and member management.
 * This class demonstrates ArrayList usage, Collections, File Handling, and Exception Handling.
 */
public class Library {
    // ArrayLists to store books and members
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private Scanner scanner;
    
    // File paths for data persistence
    private static final String BOOKS_FILE = "books.txt";
    private static final String MEMBERS_FILE = "members.txt";

    /**
     * Constructor initializes ArrayLists and Scanner
     * Automatically loads data from files
     */
    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadBooksFromFile();
        loadMembersFromFile();
    }

    /**
     * Method to add a new book to the library
     * Validates input and prevents duplicate IDs
     */
    public void addBook() {
        System.out.println("\n=== ADD NEW BOOK ===");
        
        String bookId;
        while (true) {
            System.out.print("Enter Book ID: ");
            bookId = scanner.nextLine().trim();
            
            if (!InputValidator.isValidBookId(bookId)) {
                System.out.println("Invalid Book ID! Must be alphanumeric.");
                continue;
            }
            
            if (isBookIdExists(bookId)) {
                System.out.println("Book ID already exists! Please use a different ID.");
                continue;
            }
            
            break;
        }
        
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        
        if (!InputValidator.isNotEmpty(title)) {
            System.out.println("Title cannot be empty!");
            return;
        }
        
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        
        if (!InputValidator.isNotEmpty(author)) {
            System.out.println("Author cannot be empty!");
            return;
        }
        
        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();
        
        System.out.print("Enter Publisher: ");
        String publisher = scanner.nextLine().trim();
        
        double price;
        while (true) {
            System.out.print("Enter Price: ");
            String priceInput = scanner.nextLine().trim();
            
            if (!InputValidator.isValidDouble(priceInput)) {
                System.out.println("Invalid price! Please enter a valid number.");
                continue;
            }
            
            price = Double.parseDouble(priceInput);
            
            if (!InputValidator.isValidPrice(price)) {
                System.out.println("Price must be positive!");
                continue;
            }
            
            break;
        }
        
        int quantity;
        while (true) {
            System.out.print("Enter Quantity: ");
            String quantityInput = scanner.nextLine().trim();
            
            if (!InputValidator.isValidInteger(quantityInput)) {
                System.out.println("Invalid quantity! Please enter a valid number.");
                continue;
            }
            
            quantity = Integer.parseInt(quantityInput);
            
            if (!InputValidator.isValidQuantity(quantity)) {
                System.out.println("Quantity cannot be negative!");
                continue;
            }
            
            break;
        }
        
        Book book = new Book(bookId, title, author, category, publisher, price, quantity);
        books.add(book);
        
        System.out.println("Book added successfully!");
        saveBooksToFile();
    }

    /**
     * Method to remove a book from the library
     */
    public void removeBook() {
        System.out.println("\n=== REMOVE BOOK ===");
        System.out.print("Enter Book ID to remove: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = searchBookById(bookId);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        books.remove(book);
        System.out.println("Book removed successfully!");
        saveBooksToFile();
    }

    /**
     * Method to update book details
     */
    public void updateBook() {
        System.out.println("\n=== UPDATE BOOK ===");
        System.out.print("Enter Book ID to update: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = searchBookById(bookId);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        System.out.println("Current Details:");
        displayBookHeader();
        book.displayBook();
        
        System.out.print("Enter new Title (press Enter to keep current): ");
        String title = scanner.nextLine().trim();
        if (InputValidator.isNotEmpty(title)) {
            book.setTitle(title);
        }
        
        System.out.print("Enter new Author (press Enter to keep current): ");
        String author = scanner.nextLine().trim();
        if (InputValidator.isNotEmpty(author)) {
            book.setAuthor(author);
        }
        
        System.out.print("Enter new Category (press Enter to keep current): ");
        String category = scanner.nextLine().trim();
        if (InputValidator.isNotEmpty(category)) {
            book.setCategory(category);
        }
        
        System.out.print("Enter new Publisher (press Enter to keep current): ");
        String publisher = scanner.nextLine().trim();
        if (InputValidator.isNotEmpty(publisher)) {
            book.setPublisher(publisher);
        }
        
        System.out.print("Enter new Price (press Enter to keep current): ");
        String priceInput = scanner.nextLine().trim();
        if (InputValidator.isNotEmpty(priceInput)) {
            if (InputValidator.isValidDouble(priceInput)) {
                double price = Double.parseDouble(priceInput);
                if (InputValidator.isValidPrice(price)) {
                    book.setPrice(price);
                } else {
                    System.out.println("Invalid price! Keeping current price.");
                }
            } else {
                System.out.println("Invalid price format! Keeping current price.");
            }
        }
        
        System.out.print("Enter new Quantity (press Enter to keep current): ");
        String quantityInput = scanner.nextLine().trim();
        if (InputValidator.isNotEmpty(quantityInput)) {
            if (InputValidator.isValidInteger(quantityInput)) {
                int quantity = Integer.parseInt(quantityInput);
                if (InputValidator.isValidQuantity(quantity)) {
                    book.setQuantity(quantity);
                    book.setAvailable(quantity);
                } else {
                    System.out.println("Invalid quantity! Keeping current quantity.");
                }
            } else {
                System.out.println("Invalid quantity format! Keeping current quantity.");
            }
        }
        
        System.out.println("Book updated successfully!");
        saveBooksToFile();
    }

    /**
     * Method to search book by ID
     * @param bookId The book ID to search
     * @return Book object if found, null otherwise
     */
    public Book searchBookById(String bookId) {
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId)) {
                return book;
            }
        }
        return null;
    }

    /**
     * Method to search books by title
     * @param title The title to search
     * @return ArrayList of matching books
     */
    public ArrayList<Book> searchBookByTitle(String title) {
        ArrayList<Book> matchingBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                matchingBooks.add(book);
            }
        }
        return matchingBooks;
    }

    /**
     * Method to search books by author
     * @param author The author to search
     * @return ArrayList of matching books
     */
    public ArrayList<Book> searchBookByAuthor(String author) {
        ArrayList<Book> matchingBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                matchingBooks.add(book);
            }
        }
        return matchingBooks;
    }

    /**
     * Method to display all books
     */
    public void displayBooks() {
        System.out.println("\n=== ALL BOOKS ===");
        
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        
        displayBookHeader();
        for (Book book : books) {
            book.displayBook();
        }
        
        System.out.println("Total Books: " + books.size());
    }

    /**
     * Method to add a new member
     */
    public void addMember() {
        System.out.println("\n=== ADD NEW MEMBER ===");
        
        String memberId;
        while (true) {
            System.out.print("Enter Member ID: ");
            memberId = scanner.nextLine().trim();
            
            if (!InputValidator.isValidMemberId(memberId)) {
                System.out.println("Invalid Member ID! Must be alphanumeric.");
                continue;
            }
            
            if (isMemberIdExists(memberId)) {
                System.out.println("Member ID already exists! Please use a different ID.");
                continue;
            }
            
            break;
        }
        
        System.out.print("Enter Member Name: ");
        String memberName = scanner.nextLine().trim();
        
        if (!InputValidator.isNotEmpty(memberName)) {
            System.out.println("Member name cannot be empty!");
            return;
        }
        
        String phone;
        while (true) {
            System.out.print("Enter Phone Number (10 digits): ");
            phone = scanner.nextLine().trim();
            
            if (InputValidator.isValidPhone(phone)) {
                break;
            }
            
            System.out.println("Invalid phone number! Must be 10 digits.");
        }
        
        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = scanner.nextLine().trim();
            
            if (InputValidator.isValidEmail(email)) {
                break;
            }
            
            System.out.println("Invalid email format!");
        }
        
        Member member = new Member(memberId, memberName, phone, email);
        members.add(member);
        
        System.out.println("Member added successfully!");
        saveMembersToFile();
    }

    /**
     * Method to remove a member
     */
    public void removeMember() {
        System.out.println("\n=== REMOVE MEMBER ===");
        System.out.print("Enter Member ID to remove: ");
        String memberId = scanner.nextLine().trim();
        
        Member member = searchMemberById(memberId);
        
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        members.remove(member);
        System.out.println("Member removed successfully!");
        saveMembersToFile();
    }

    /**
     * Method to display all members
     */
    public void displayMembers() {
        System.out.println("\n=== ALL MEMBERS ===");
        
        if (members.isEmpty()) {
            System.out.println("No members registered in the library.");
            return;
        }
        
        displayMemberHeader();
        for (Member member : members) {
            member.displayMember();
        }
        
        System.out.println("Total Members: " + members.size());
    }

    /**
     * Method to issue a book to a member
     */
    public void issueBook() {
        System.out.println("\n=== ISSUE BOOK ===");
        
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = searchBookById(bookId);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        if (book.getAvailable() <= 0) {
            System.out.println("Book is not available for issue!");
            return;
        }
        
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        
        Member member = searchMemberById(memberId);
        
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        book.setAvailable(book.getAvailable() - 1);
        System.out.println("Book issued successfully to " + member.getMemberName());
        saveBooksToFile();
    }

    /**
     * Method to return a book
     */
    public void returnBook() {
        System.out.println("\n=== RETURN BOOK ===");
        
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = searchBookById(bookId);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        if (book.getAvailable() >= book.getQuantity()) {
            System.out.println("All copies are already available!");
            return;
        }
        
        book.setAvailable(book.getAvailable() + 1);
        System.out.println("Book returned successfully!");
        saveBooksToFile();
    }

    /**
     * Method to save books to file
     */
    public void saveBooksToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BOOKS_FILE))) {
            for (Book book : books) {
                writer.println(book.toString());
            }
            System.out.println("Books saved to file successfully!");
        } catch (IOException e) {
            System.out.println("Error saving books to file: " + e.getMessage());
        }
    }

    /**
     * Method to load books from file
     */
    public void loadBooksFromFile() {
        File file = new File(BOOKS_FILE);
        if (!file.exists()) {
            System.out.println("Books file not found. Starting with empty book list.");
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Book book = Book.fromString(line);
                if (book != null) {
                    books.add(book);
                }
            }
            System.out.println("Books loaded from file successfully!");
        } catch (IOException e) {
            System.out.println("Error loading books from file: " + e.getMessage());
        }
    }

    /**
     * Method to save members to file
     */
    public void saveMembersToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member member : members) {
                writer.println(member.toString());
            }
            System.out.println("Members saved to file successfully!");
        } catch (IOException e) {
            System.out.println("Error saving members to file: " + e.getMessage());
        }
    }

    /**
     * Method to load members from file
     */
    public void loadMembersFromFile() {
        File file = new File(MEMBERS_FILE);
        if (!file.exists()) {
            System.out.println("Members file not found. Starting with empty member list.");
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5 && parts[4].equals("LIBRARIAN")) {
                    Librarian librarian = Librarian.fromString(line);
                    if (librarian != null) {
                        members.add(librarian);
                    }
                } else if (parts.length == 4) {
                    Member member = Member.fromString(line);
                    if (member != null) {
                        members.add(member);
                    }
                }
            }
            System.out.println("Members loaded from file successfully!");
        } catch (IOException e) {
            System.out.println("Error loading members from file: " + e.getMessage());
        }
    }

    /**
     * Method to generate library report
     */
    public void generateReport() {
        System.out.println("\n=== LIBRARY REPORT ===");
        
        int totalBooks = books.size();
        int availableBooks = 0;
        int issuedBooks = 0;
        int totalMembers = members.size();
        
        for (Book book : books) {
            availableBooks += book.getAvailable();
            issuedBooks += (book.getQuantity() - book.getAvailable());
        }
        
        System.out.println("----------------------------------------");
        System.out.printf("%-25s : %d%n", "Total Books", totalBooks);
        System.out.printf("%-25s : %d%n", "Available Books", availableBooks);
        System.out.printf("%-25s : %d%n", "Issued Books", issuedBooks);
        System.out.printf("%-25s : %d%n", "Total Members", totalMembers);
        System.out.println("----------------------------------------");
    }

    /**
     * Method to search for books with multiple options
     */
    public void searchBook() {
        System.out.println("\n=== SEARCH BOOK ===");
        System.out.println("1. Search by Book ID");
        System.out.println("2. Search by Title");
        System.out.println("3. Search by Author");
        System.out.print("Enter your choice: ");
        
        String choice = scanner.nextLine().trim();
        
        switch (choice) {
            case "1":
                System.out.print("Enter Book ID: ");
                String bookId = scanner.nextLine().trim();
                Book book = searchBookById(bookId);
                if (book != null) {
                    displayBookHeader();
                    book.displayBook();
                } else {
                    System.out.println("Book not found!");
                }
                break;
                
            case "2":
                System.out.print("Enter Title: ");
                String title = scanner.nextLine().trim();
                ArrayList<Book> booksByTitle = searchBookByTitle(title);
                if (!booksByTitle.isEmpty()) {
                    displayBookHeader();
                    for (Book b : booksByTitle) {
                        b.displayBook();
                    }
                    System.out.println("Found " + booksByTitle.size() + " book(s).");
                } else {
                    System.out.println("No books found with that title!");
                }
                break;
                
            case "3":
                System.out.print("Enter Author: ");
                String author = scanner.nextLine().trim();
                ArrayList<Book> booksByAuthor = searchBookByAuthor(author);
                if (!booksByAuthor.isEmpty()) {
                    displayBookHeader();
                    for (Book b : booksByAuthor) {
                        b.displayBook();
                    }
                    System.out.println("Found " + booksByAuthor.size() + " book(s).");
                } else {
                    System.out.println("No books found by that author!");
                }
                break;
                
            default:
                System.out.println("Invalid choice!");
        }
    }

    /**
     * Helper method to check if book ID exists
     * @param bookId The book ID to check
     * @return true if exists, false otherwise
     */
    private boolean isBookIdExists(String bookId) {
        return searchBookById(bookId) != null;
    }

    /**
     * Helper method to check if member ID exists
     * @param memberId The member ID to check
     * @return true if exists, false otherwise
     */
    private boolean isMemberIdExists(String memberId) {
        return searchMemberById(memberId) != null;
    }

    /**
     * Helper method to search member by ID
     * @param memberId The member ID to search
     * @return Member object if found, null otherwise
     */
    private Member searchMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }
        return null;
    }

    /**
     * Helper method to display book table header
     */
    private void displayBookHeader() {
        System.out.printf("%-15s %-30s %-20s %-15s %-20s %-10s %-8s %-8s%n",
                "Book ID", "Title", "Author", "Category", "Publisher", "Price", "Qty", "Avail");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------");
    }

    /**
     * Helper method to display member table header
     */
    private void displayMemberHeader() {
        System.out.printf("%-15s %-25s %-15s %-30s%n",
                "Member ID", "Name", "Phone", "Email");
        System.out.println("--------------------------------------------------------------------------------");
    }

    /**
     * Method to close scanner
     */
    public void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
