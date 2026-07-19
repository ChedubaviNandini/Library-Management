package com.library.service;

import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Person;
import com.library.model.Manageable;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.util.ConsoleHelper;
import com.library.util.InputValidator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LibraryService class implements the Manageable interface and provides all library operations.
 * This class demonstrates the Service layer pattern and implements CRUD operations.
 * It manages books and members using ArrayList and provides business logic for library operations.
 */
public class LibraryService implements Manageable<Book> {
    
    private ArrayList<Book> books;
    private ArrayList<Person> members;
    private BookRepository bookRepository;
    private MemberRepository memberRepository;
    
    /**
     * Constructor initializes the service and loads data from files.
     */
    public LibraryService() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.bookRepository = new BookRepository();
        this.memberRepository = new MemberRepository();
        loadData();
    }
    
    /**
     * Loads data from files on startup.
     */
    private void loadData() {
        books = new ArrayList<>(bookRepository.loadAllBooks());
        members = new ArrayList<>(memberRepository.loadAllMembers());
        ConsoleHelper.printMessage("Data loaded successfully!");
    }
    
    /**
     * Saves data to files.
     */
    public void saveData() {
        bookRepository.saveAllBooks(books);
        memberRepository.saveAllMembers(members);
    }
    
    // ==================== Manageable Interface Implementation ====================
    
    @Override
    public boolean add(Book book) {
        if (bookRepository.bookIdExists(book.getBookId())) {
            ConsoleHelper.printMessage("Book ID already exists!");
            return false;
        }
        books.add(book);
        saveData();
        return true;
    }
    
    @Override
    public boolean remove(Book book) {
        if (books.remove(book)) {
            saveData();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean update(Book book) {
        int index = findBookIndex(book.getBookId());
        if (index != -1) {
            books.set(index, book);
            saveData();
            return true;
        }
        return false;
    }
    
    @Override
    public Book search(String searchTerm) {
        return bookRepository.findBookById(searchTerm);
    }
    
    // ==================== Book Operations ====================
    
    /**
     * Adds a new book with user input.
     */
    public void addBook() {
        ConsoleHelper.printHeader("ADD NEW BOOK");
        
        String bookId;
        while (true) {
            bookId = ConsoleHelper.readBookId("Enter Book ID: ");
            if (!bookRepository.bookIdExists(bookId)) {
                break;
            }
            ConsoleHelper.printMessage("Book ID already exists! Please use a different ID.");
        }
        
        String title = ConsoleHelper.readNonEmptyString("Enter Title: ");
        String author = ConsoleHelper.readNonEmptyString("Enter Author: ");
        String category = ConsoleHelper.readNonEmptyString("Enter Category: ");
        String publisher = ConsoleHelper.readNonEmptyString("Enter Publisher: ");
        String isbn = ConsoleHelper.readNonEmptyString("Enter ISBN: ");
        
        double price = ConsoleHelper.readPrice("Enter Price: ");
        int quantity = ConsoleHelper.readQuantity("Enter Quantity: ");
        
        Book book = new Book(bookId, title, author, category, publisher, isbn, price, quantity);
        
        if (add(book)) {
            ConsoleHelper.printMessage("Book added successfully!");
        }
    }
    
    /**
     * Removes a book by ID.
     */
    public void removeBook() {
        ConsoleHelper.printHeader("REMOVE BOOK");
        
        String bookId = ConsoleHelper.readBookId("Enter Book ID to remove: ");
        Book book = search(bookId);
        
        if (book == null) {
            ConsoleHelper.printMessage("Book not found!");
            return;
        }
        
        if (remove(book)) {
            ConsoleHelper.printMessage("Book removed successfully!");
        }
    }
    
    /**
     * Updates an existing book.
     */
    public void updateBook() {
        ConsoleHelper.printHeader("UPDATE BOOK");
        
        String bookId = ConsoleHelper.readBookId("Enter Book ID to update: ");
        Book book = search(bookId);
        
        if (book == null) {
            ConsoleHelper.printMessage("Book not found!");
            return;
        }
        
        ConsoleHelper.printMessage("Current Details:");
        displayBookHeader();
        book.displayBook();
        
        String title = ConsoleHelper.readString("Enter new Title (press Enter to keep current): ");
        if (InputValidator.isNotEmpty(title)) {
            book.setTitle(title);
        }
        
        String author = ConsoleHelper.readString("Enter new Author (press Enter to keep current): ");
        if (InputValidator.isNotEmpty(author)) {
            book.setAuthor(author);
        }
        
        String category = ConsoleHelper.readString("Enter new Category (press Enter to keep current): ");
        if (InputValidator.isNotEmpty(category)) {
            book.setCategory(category);
        }
        
        String publisher = ConsoleHelper.readString("Enter new Publisher (press Enter to keep current): ");
        if (InputValidator.isNotEmpty(publisher)) {
            book.setPublisher(publisher);
        }
        
        String priceInput = ConsoleHelper.readString("Enter new Price (press Enter to keep current): ");
        if (InputValidator.isNotEmpty(priceInput)) {
            if (InputValidator.isValidDouble(priceInput)) {
                double price = Double.parseDouble(priceInput);
                if (InputValidator.isValidPrice(price)) {
                    book.setPrice(price);
                } else {
                    ConsoleHelper.printMessage("Invalid price! Keeping current price.");
                }
            } else {
                ConsoleHelper.printMessage("Invalid price format! Keeping current price.");
            }
        }
        
        String quantityInput = ConsoleHelper.readString("Enter new Quantity (press Enter to keep current): ");
        if (InputValidator.isNotEmpty(quantityInput)) {
            if (InputValidator.isValidInteger(quantityInput)) {
                int quantity = Integer.parseInt(quantityInput);
                if (InputValidator.isValidQuantity(quantity)) {
                    book.setQuantity(quantity);
                    book.setAvailableQuantity(quantity);
                } else {
                    ConsoleHelper.printMessage("Invalid quantity! Keeping current quantity.");
                }
            } else {
                ConsoleHelper.printMessage("Invalid quantity format! Keeping current quantity.");
            }
        }
        
        if (update(book)) {
            ConsoleHelper.printMessage("Book updated successfully!");
        }
    }
    
    /**
     * Searches for books with various options.
     */
    public void searchBook() {
        ConsoleHelper.printHeader("SEARCH BOOK");
        ConsoleHelper.printMessage("1. Search by Book ID");
        ConsoleHelper.printMessage("2. Search by Title");
        ConsoleHelper.printMessage("3. Search by Author");
        
        int choice = ConsoleHelper.readMenuChoice("Enter your choice: ", 3);
        
        switch (choice) {
            case 1:
                searchBookById();
                break;
            case 2:
                searchBookByTitle();
                break;
            case 3:
                searchBookByAuthor();
                break;
        }
    }
    
    /**
     * Searches for a book by ID.
     */
    private void searchBookById() {
        String bookId = ConsoleHelper.readBookId("Enter Book ID: ");
        Book book = search(bookId);
        
        if (book != null) {
            displayBookHeader();
            book.displayBook();
        } else {
            ConsoleHelper.printMessage("Book not found!");
        }
    }
    
    /**
     * Searches for books by title.
     */
    private void searchBookByTitle() {
        String title = ConsoleHelper.readString("Enter Title: ");
        List<Book> matchingBooks = bookRepository.findBooksByTitle(title);
        
        if (!matchingBooks.isEmpty()) {
            displayBookHeader();
            for (Book book : matchingBooks) {
                book.displayBook();
            }
            ConsoleHelper.printMessage("Found " + matchingBooks.size() + " book(s).");
        } else {
            ConsoleHelper.printMessage("No books found with that title!");
        }
    }
    
    /**
     * Searches for books by author.
     */
    private void searchBookByAuthor() {
        String author = ConsoleHelper.readString("Enter Author: ");
        List<Book> matchingBooks = bookRepository.findBooksByAuthor(author);
        
        if (!matchingBooks.isEmpty()) {
            displayBookHeader();
            for (Book book : matchingBooks) {
                book.displayBook();
            }
            ConsoleHelper.printMessage("Found " + matchingBooks.size() + " book(s).");
        } else {
            ConsoleHelper.printMessage("No books found by that author!");
        }
    }
    
    /**
     * Displays all books.
     */
    public void displayBooks() {
        ConsoleHelper.printHeader("ALL BOOKS");
        
        if (books.isEmpty()) {
            ConsoleHelper.printMessage("No books available in the library.");
            return;
        }
        
        displayBookHeader();
        for (Book book : books) {
            book.displayBook();
        }
        
        ConsoleHelper.printMessage("Total Books: " + books.size());
    }
    
    /**
     * Helper method to display book table header.
     */
    private void displayBookHeader() {
        ConsoleHelper.printf("%-12s %-30s %-20s %-15s %-20s %-15s %-10s %-8s %-8s%n",
                "Book ID", "Title", "Author", "Category", "Publisher", "ISBN", "Price", "Qty", "Avail");
        ConsoleHelper.printSeparator();
    }
    
    // ==================== Member Operations ====================
    
    /**
     * Adds a new member with user input.
     */
    public void addMember() {
        ConsoleHelper.printHeader("ADD NEW MEMBER");
        
        String memberId;
        while (true) {
            memberId = ConsoleHelper.readMemberId("Enter Member ID: ");
            if (!memberRepository.memberIdExists(memberId)) {
                break;
            }
            ConsoleHelper.printMessage("Member ID already exists! Please use a different ID.");
        }
        
        String name = ConsoleHelper.readNonEmptyString("Enter Member Name: ");
        String phone = ConsoleHelper.readPhone("Enter Phone Number (10 digits): ");
        String email = ConsoleHelper.readEmail("Enter Email: ");
        String membershipType = ConsoleHelper.readNonEmptyString("Enter Membership Type (Regular/Premium): ");
        
        Member member = new Member(memberId, name, phone, email, membershipType);
        members.add(member);
        saveData();
        
        ConsoleHelper.printMessage("Member added successfully!");
    }
    
    /**
     * Removes a member by ID.
     */
    public void removeMember() {
        ConsoleHelper.printHeader("REMOVE MEMBER");
        
        String memberId = ConsoleHelper.readMemberId("Enter Member ID to remove: ");
        Person member = memberRepository.findMemberById(memberId);
        
        if (member == null) {
            ConsoleHelper.printMessage("Member not found!");
            return;
        }
        
        members.remove(member);
        saveData();
        ConsoleHelper.printMessage("Member removed successfully!");
    }
    
    /**
     * Displays all members.
     */
    public void displayMembers() {
        ConsoleHelper.printHeader("ALL MEMBERS");
        
        if (members.isEmpty()) {
            ConsoleHelper.printMessage("No members registered in the library.");
            return;
        }
        
        displayMemberHeader();
        for (Person person : members) {
            person.displayDetails();
        }
        
        ConsoleHelper.printMessage("Total Members: " + members.size());
    }
    
    /**
     * Searches for members by ID.
     */
    public void searchMember() {
        ConsoleHelper.printHeader("SEARCH MEMBER");
        
        String memberId = ConsoleHelper.readMemberId("Enter Member ID: ");
        Person member = memberRepository.findMemberById(memberId);
        
        if (member != null) {
            displayMemberHeader();
            member.displayDetails();
        } else {
            ConsoleHelper.printMessage("Member not found!");
        }
    }
    
    /**
     * Helper method to display member table header.
     */
    private void displayMemberHeader() {
        ConsoleHelper.printf("%-15s %-25s %-15s %-30s %-15s %-10s%n",
                "ID", "Name", "Phone", "Email", "Type/Designation", "Books");
        ConsoleHelper.printSeparator();
    }
    
    // ==================== Circulation Operations ====================
    
    /**
     * Issues a book to a member.
     */
    public void issueBook() {
        ConsoleHelper.printHeader("ISSUE BOOK");
        
        String bookId = ConsoleHelper.readBookId("Enter Book ID: ");
        Book book = search(bookId);
        
        if (book == null) {
            ConsoleHelper.printMessage("Book not found!");
            return;
        }
        
        if (book.getAvailableQuantity() <= 0) {
            ConsoleHelper.printMessage("Book is not available for issue!");
            return;
        }
        
        String memberId = ConsoleHelper.readMemberId("Enter Member ID: ");
        Person person = memberRepository.findMemberById(memberId);
        
        if (person == null) {
            ConsoleHelper.printMessage("Member not found!");
            return;
        }
        
        if (!(person instanceof Member)) {
            ConsoleHelper.printMessage("Cannot issue book to librarian!");
            return;
        }
        
        Member member = (Member) person;
        if (book.issue()) {
            member.addIssuedBook(bookId);
            saveData();
            ConsoleHelper.printMessage("Book issued successfully to " + member.getName());
        } else {
            ConsoleHelper.printMessage("Failed to issue book!");
        }
    }
    
    /**
     * Returns a book from a member.
     */
    public void returnBook() {
        ConsoleHelper.printHeader("RETURN BOOK");
        
        String bookId = ConsoleHelper.readBookId("Enter Book ID: ");
        Book book = search(bookId);
        
        if (book == null) {
            ConsoleHelper.printMessage("Book not found!");
            return;
        }
        
        if (book.getAvailableQuantity() >= book.getQuantity()) {
            ConsoleHelper.printMessage("All copies are already available!");
            return;
        }
        
        String memberId = ConsoleHelper.readMemberId("Enter Member ID: ");
        Person person = memberRepository.findMemberById(memberId);
        
        if (person == null) {
            ConsoleHelper.printMessage("Member not found!");
            return;
        }
        
        if (!(person instanceof Member)) {
            ConsoleHelper.printMessage("Invalid member type!");
            return;
        }
        
        Member member = (Member) person;
        if (book.returnBook()) {
            member.removeIssuedBook(bookId);
            saveData();
            ConsoleHelper.printMessage("Book returned successfully!");
        } else {
            ConsoleHelper.printMessage("Failed to return book!");
        }
    }
    
    // ==================== Report Generation ====================
    
    /**
     * Generates a comprehensive library report.
     */
    public void generateReport() {
        ConsoleHelper.printHeader("LIBRARY REPORT");
        
        int totalBooks = books.size();
        int availableBooks = 0;
        int issuedBooks = 0;
        int totalMembers = members.size();
        
        for (Book book : books) {
            availableBooks += book.getAvailableQuantity();
            issuedBooks += (book.getQuantity() - book.getAvailableQuantity());
        }
        
        // Books by category
        Map<String, Integer> booksByCategory = new HashMap<>();
        for (Book book : books) {
            booksByCategory.put(book.getCategory(), 
                booksByCategory.getOrDefault(book.getCategory(), 0) + 1);
        }
        
        ConsoleHelper.printSeparator();
        ConsoleHelper.printf("%-30s : %d%n", "Total Books", totalBooks);
        ConsoleHelper.printf("%-30s : %d%n", "Available Books", availableBooks);
        ConsoleHelper.printf("%-30s : %d%n", "Issued Books", issuedBooks);
        ConsoleHelper.printf("%-30s : %d%n", "Total Members", totalMembers);
        ConsoleHelper.printSeparator();
        
        ConsoleHelper.printMessage("\nBooks by Category:");
        for (Map.Entry<String, Integer> entry : booksByCategory.entrySet()) {
            ConsoleHelper.printf("%-30s : %d%n", entry.getKey(), entry.getValue());
        }
        ConsoleHelper.printSeparator();
    }
    
    // ==================== Helper Methods ====================
    
    /**
     * Finds the index of a book in the list.
     * @param bookId The book ID to search for
     * @return Index of the book, or -1 if not found
     */
    private int findBookIndex(String bookId) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId().equalsIgnoreCase(bookId)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Gets the list of books.
     * @return ArrayList of books
     */
    public ArrayList<Book> getBooks() {
        return books;
    }
    
    /**
     * Gets the list of members.
     * @return ArrayList of members
     */
    public ArrayList<Person> getMembers() {
        return members;
    }
}
