package com.library.gui;

import com.library.model.Book;
import com.library.util.InputValidator;

import javax.swing.*;
import java.awt.*;

/**
 * BookDialog is a modal dialog for adding or editing books.
 * Provides form fields for all book properties with validation.
 */
public class BookDialog extends JDialog {
    
    private JTextField bookIdField;
    private JTextField titleField;
    private JTextField authorField;
    private JTextField categoryField;
    private JTextField publisherField;
    private JTextField isbnField;
    private JTextField priceField;
    private JTextField quantityField;
    
    private boolean confirmed;
    private Book book;
    private boolean isEditMode;
    
    /**
     * Constructor for adding a new book.
     * @param parent Parent frame
     * @param title Dialog title
     */
    public BookDialog(JFrame parent, String title) {
        this(parent, title, null);
    }
    
    /**
     * Constructor for editing an existing book.
     * @param parent Parent frame
     * @param title Dialog title
     * @param book Book to edit (null for add mode)
     */
    public BookDialog(JFrame parent, String title, Book book) {
        super(parent, title, true);
        this.book = book;
        this.isEditMode = (book != null);
        initializeUI();
        
        if (isEditMode) {
            populateFields();
            bookIdField.setEditable(false);
        }
    }
    
    /**
     * Initializes the user interface components.
     */
    private void initializeUI() {
        setSize(500, 450);
        setLocationRelativeTo(getParent());
        setResizable(false);
        
        JPanel mainPanel = ThemeManager.createStyledPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create form panel
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // Create button panel
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
    }
    
    /**
     * Creates the form panel with input fields.
     * @return Form panel
     */
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(ThemeManager.PANEL_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Book ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Book ID:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        bookIdField = ThemeManager.createStyledTextField(20);
        panel.add(bookIdField, gbc);
        
        // Title
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel
("Title:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        titleField = ThemeManager.createStyledTextField(20);
        panel.add(titleField, gbc);
        
        // Author
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Author:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        authorField = ThemeManager.createStyledTextField(20);
        panel.add(authorField, gbc);
        
        // Category
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Category:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        categoryField = ThemeManager.createStyledTextField(20);
        panel.add(categoryField, gbc);
        
        // Publisher
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Publisher:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        publisherField = ThemeManager.createStyledTextField(20);
        panel.add(publisherField, gbc);
        
        // ISBN
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("ISBN:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        isbnField = ThemeManager.createStyledTextField(20);
        panel.add(isbnField, gbc);
        
        // Price
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Price:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        priceField = ThemeManager.createStyledTextField(20);
        panel.add(priceField, gbc);
        
        // Quantity
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Quantity:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        quantityField = ThemeManager.createStyledTextField(20);
        panel.add(quantityField, gbc);
        
        return panel;
    }
    
    /**
     * Creates the button panel.
     * @return Button panel
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.setBackground(ThemeManager.PANEL_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JButton saveButton = ThemeManager.createStyledButton("Save");
        saveButton.addActionListener(e -> saveBook());
        panel.add(saveButton);
        
        JButton cancelButton = ThemeManager.createStyledButton("Cancel", ThemeManager.ACCENT_COLOR);
        cancelButton.addActionListener(e -> cancel());
        panel.add(cancelButton);
        
        return panel;
    }
    
    /**
     * Populates fields with existing book data.
     */
    private void populateFields() {
        if (book != null) {
            bookIdField.setText(book.getBookId());
            titleField.setText(book.getTitle());
            authorField.setText(book.getAuthor());
            categoryField.setText(book.getCategory());
            publisherField.setText(book.getPublisher());
            isbnField.setText(book.getIsbn());
            priceField.setText(String.valueOf(book.getPrice()));
            quantityField.setText(String.valueOf(book.getQuantity()));
        }
    }
    
    /**
     * Validates and saves the book.
     */
    private void saveBook() {
        // Validate all fields
        String bookId = bookIdField.getText().trim();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String category = categoryField.getText().trim();
        String publisher = publisherField.getText().trim();
        String isbn = isbnField.getText().trim();
        String priceText = priceField.getText().trim();
        String quantityText = quantityField.getText().trim();
        
        // Validation
        if (!InputValidator.isValidBookId(bookId)) {
            JOptionPane.showMessageDialog(this, "Invalid Book ID! Must be alphanumeric.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Author cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (category.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Category cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (publisher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Publisher cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ISBN cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!InputValidator.isValidDouble(priceText)) {
            JOptionPane.showMessageDialog(this, "Invalid price format.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        double price = Double.parseDouble(priceText);
        if (!InputValidator.isValidPrice(price)) {
            JOptionPane.showMessageDialog(this, "Price must be positive.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!InputValidator.isValidInteger(quantityText)) {
            JOptionPane.showMessageDialog(this, "Invalid quantity format.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int quantity = Integer.parseInt(quantityText);
        if (!InputValidator.isValidQuantity(quantity)) {
            JOptionPane.showMessageDialog(this, "Quantity cannot be negative.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Create or update book
        if (isEditMode) {
            book.setTitle(title);
            book.setAuthor(author);
            book.setCategory(category);
            book.setPublisher(publisher);
            book.setIsbn(isbn);
            book.setPrice(price);
            book.setQuantity(quantity);
            book.setAvailableQuantity(quantity);
        } else {
            book = new Book(bookId, title, author, category, publisher, isbn, price, quantity);
        }
        
        confirmed = true;
        dispose();
    }
    
    /**
     * Cancels the dialog.
     */
    private void cancel() {
        confirmed = false;
        dispose();
    }
    
    /**
     * Returns whether the dialog was confirmed.
     * @return true if confirmed, false otherwise
     */
    public boolean isConfirmed() {
        return confirmed;
    }
    
    /**
     * Returns the book object.
     * @return Book object
     */
    public Book getBook() {
        return book;
    }
}
