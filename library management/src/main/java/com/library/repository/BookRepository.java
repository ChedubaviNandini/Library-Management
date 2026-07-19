package com.library.repository;

import com.library.model.Book;
import com.library.util.FileManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * BookRepository class handles data persistence for Book objects.
 * This class demonstrates the Repository pattern for data access.
 * It provides methods to load and save books from/to file storage.
 */
public class BookRepository {
    
    private static final String BOOKS_FILE = "books.txt";
    
    /**
     * Loads all books from the file.
     * @return List of Book objects
     */
    public List<Book> loadAllBooks() {
        List<Book> books = new ArrayList<>();
        try {
            List<String> lines = FileManager.readFile(BOOKS_FILE);
            for (String line : lines) {
                Book book = Book.fromString(line);
                if (book != null) {
                    books.add(book);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading books: " + e.getMessage());
        }
        return books;
    }
    
    /**
     * Saves all books to the file.
     * @param books List of Book objects to save
     */
    public void saveAllBooks(List<Book> books) {
        List<String> lines = new ArrayList<>();
        for (Book book : books) {
            lines.add(book.toString());
        }
        try {
            FileManager.writeFile(BOOKS_FILE, lines);
            System.out.println("Books saved successfully!");
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
    }
    
    /**
     * Adds a single book to the file.
     * @param book The Book object to add
     */
    public void addBook(Book book) {
        try {
            FileManager.appendToFile(BOOKS_FILE, book.toString());
        } catch (IOException e) {
            System.err.println("Error adding book: " + e.getMessage());
        }
    }
    
    /**
     * Checks if a book ID exists in the repository.
     * @param bookId The book ID to check
     * @return true if exists, false otherwise
     */
    public boolean bookIdExists(String bookId) {
        List<Book> books = loadAllBooks();
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Finds a book by ID.
     * @param bookId The book ID to search for
     * @return The Book object if found, null otherwise
     */
    public Book findBookById(String bookId) {
        List<Book> books = loadAllBooks();
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId)) {
                return book;
            }
        }
        return null;
    }
    
    /**
     * Finds books by title.
     * @param title The title to search for
     * @return List of matching Book objects
     */
    public List<Book> findBooksByTitle(String title) {
        List<Book> books = loadAllBooks();
        List<Book> matchingBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                matchingBooks.add(book);
            }
        }
        return matchingBooks;
    }
    
    /**
     * Finds books by author.
     * @param author The author to search for
     * @return List of matching Book objects
     */
    public List<Book> findBooksByAuthor(String author) {
        List<Book> books = loadAllBooks();
        List<Book> matchingBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                matchingBooks.add(book);
            }
        }
        return matchingBooks;
    }
    
    /**
     * Gets the total count of books.
     * @return Total number of books
     */
    public int getTotalBookCount() {
        return loadAllBooks().size();
    }
    
    /**
     * Gets the total available books count.
     * @return Total number of available books
     */
    public int getTotalAvailableBooks() {
        List<Book> books = loadAllBooks();
        int total = 0;
        for (Book book : books) {
            total += book.getAvailableQuantity();
        }
        return total;
    }
    
    /**
     * Gets the total issued books count.
     * @return Total number of issued books
     */
    public int getTotalIssuedBooks() {
        List<Book> books = loadAllBooks();
        int total = 0;
        for (Book book : books) {
            total += (book.getQuantity() - book.getAvailableQuantity());
        }
        return total;
    }
}
