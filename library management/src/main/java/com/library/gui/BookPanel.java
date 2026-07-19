package com.library.gui;

import com.library.model.Book;
import com.library.service.LibraryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

/**
 * BookPanel displays and manages books in a JTable.
 * Provides functionality to add, edit, delete, search, and export books.
 */
public class BookPanel extends JPanel {
    
    private LibraryService libraryService;
    private MainFrame mainFrame;
    
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> searchTypeCombo;
    
    /**
     * Constructor initializes the book panel.
     * @param libraryService Library service instance
     * @param mainFrame Main frame reference
     */
    public BookPanel(LibraryService libraryService, MainFrame mainFrame) {
        this.libraryService = libraryService;
        this.mainFrame = mainFrame;
        initializeUI();
        refreshTable();
    }
    
    /**
     * Initializes the user interface components.
     */
    private void initializeUI() {
        setLayout(new BorderLayout());
        setBackground(ThemeManager.BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create title panel
        JPanel titlePanel = createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);
        
        // Create toolbar panel
        JPanel toolbarPanel = createToolbarPanel();
        add(toolbarPanel, BorderLayout.NORTH);
        
        // Create table panel
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
    }
    
    /**
     * Creates the title panel.
     * @return Title panel
     */
    private JPanel createTitlePanel() {
        JPanel panel = ThemeManager.createStyledPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JLabel titleLabel = ThemeManager.createHeaderLabel("Books Management");
        panel.add(titleLabel, BorderLayout.WEST);
        
        return panel;
    }
    
    /**
     * Creates the toolbar panel with buttons and search.
     * @return Toolbar panel
     */
    private JPanel createToolbarPanel() {
        JPanel panel = ThemeManager.createStyledPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(ThemeManager.PANEL_COLOR);
        
        JButton addButton = ThemeManager.createStyledButton("Add Book");
        addButton.addActionListener(e -> addBook());
        buttonPanel.add(addButton);
        
        JButton editButton = ThemeManager.createStyledButton("Edit Book");
        editButton.addActionListener(e -> editBook());
        buttonPanel.add(editButton);
        
        JButton deleteButton = ThemeManager.createStyledButton("Delete Book");
        deleteButton.setBackground(ThemeManager.ACCENT_COLOR);
        deleteButton.addActionListener(e -> deleteBook());
        buttonPanel.add(deleteButton);
        
        JButton refreshButton = ThemeManager.createStyledButton("Refresh");
        refreshButton.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshButton);
        
        JButton exportButton = ThemeManager.createStyledButton("Export");
        exportButton.setBackground(ThemeManager.SUCCESS_COLOR);
        exportButton.addActionListener(e -> exportBooks());
        buttonPanel.add(exportButton);
        
        panel.add(buttonPanel, BorderLayout.WEST);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setBackground(ThemeManager.PANEL_COLOR);
        
        searchPanel.add(ThemeManager.createStyledLabel("Search:"));
        
        searchTypeCombo = new JComboBox<>(new String[]{"ID", "Title", "Author", "Category"});
        searchTypeCombo.setFont(ThemeManager.NORMAL_FONT);
        searchPanel.add(searchTypeCombo);
        
        searchField = ThemeManager.createStyledTextField(20);
        searchPanel.add(searchField);
        
        JButton searchButton = ThemeManager.createStyledButton("Search");
        searchButton.addActionListener(e -> searchBooks());
        searchPanel.add(searchButton);
        
        panel.add(searchPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    /**
     * Creates the table panel with JTable.
     * @return Table panel
     */
    private JPanel createTablePanel() {
        JPanel panel = ThemeManager.createStyledPanel();
        panel.setLayout(new BorderLayout());
        
        // Create table model
        String[] columnNames = {"Book ID", "Title", "Author", "Category", "Publisher", "ISBN", "Price", "Quantity", "Available"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        // Create table
        bookTable = new JTable(tableModel);
        bookTable.setFont(ThemeManager.NORMAL_FONT);
        bookTable.setRowHeight(25);
        bookTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookTable.getTableHeader().setFont(ThemeManager.TITLE_FONT);
        
        // Add double-click listener for editing
        bookTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    editBook();
                }
            }
        });
        
        // Create scroll pane
        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeManager.BORDER_COLOR));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Refreshes the table with current book data.
     */
    public void refreshTable() {
        tableModel.setRowCount(0);
        
        for (Book book : libraryService.getBooks()) {
            Object[] row = {
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getPublisher(),
                book.getIsbn(),
                String.format("%.2f", book.getPrice()),
                book.getQuantity(),
                book.getAvailableQuantity()
            };
            tableModel.addRow(row);
        }
        
        mainFrame.setStatus("Books table refreshed");
    }
    
    /**
     * Opens dialog to add a new book.
     */
    private void addBook() {
        BookDialog dialog = new BookDialog(mainFrame, "Add Book", null);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            Book book = dialog.getBook();
            if (libraryService.add(book)) {
                refreshTable();
                JOptionPane.showMessageDialog(mainFrame, "Book added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(mainFrame, "Failed to add book. Book ID may already exist.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Opens dialog to edit selected book.
     */
    private void editBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(mainFrame, "Please select a book to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String bookId = (String) tableModel.getValueAt(selectedRow, 0);
        Book book = libraryService.search(bookId);
        
        if (book != null) {
            BookDialog dialog = new BookDialog(mainFrame, "Edit Book", book);
            dialog.setVisible(true);
            
            if (dialog.isConfirmed()) {
                Book updatedBook = dialog.getBook();
                if (libraryService.update(updatedBook)) {
                    refreshTable();
                    JOptionPane.showMessageDialog(mainFrame, "Book updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(mainFrame, "Failed to update book.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    /**
     * Deletes the selected book.
     */
    private void deleteBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(mainFrame, "Please select a book to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String bookId = (String) tableModel.getValueAt(selectedRow, 0);
        Book book = libraryService.search(bookId);
        
        if (book != null) {
            int option = JOptionPane.showConfirmDialog(mainFrame, 
                "Are you sure you want to delete this book?", 
                "Confirm Delete", 
                JOptionPane.YES_NO_OPTION);
            
            if (option == JOptionPane.YES_OPTION) {
                if (libraryService.remove(book)) {
                    refreshTable();
                    JOptionPane.showMessageDialog(mainFrame, "Book deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(mainFrame, "Failed to delete book.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    /**
     * Searches books based on selected criteria.
     */
    private void searchBooks() {
        String searchText = searchField.getText().trim();
        String searchType = (String) searchTypeCombo.getSelectedItem();
        
        if (searchText.isEmpty()) {
            refreshTable();
            return;
        }
        
        tableModel.setRowCount(0);
        
        for (Book book : libraryService.getBooks()) {
            boolean match = false;
            
            switch (searchType) {
                case "ID":
                    match = book.getBookId().toLowerCase().contains(searchText.toLowerCase());
                    break;
                case "Title":
                    match = book.getTitle().toLowerCase().contains(searchText.toLowerCase());
                    break;
                case "Author":
                    match = book.getAuthor().toLowerCase().contains(searchText.toLowerCase());
                    break;
                case "Category":
                    match = book.getCategory().toLowerCase().contains(searchText.toLowerCase());
                    break;
            }
            
            if (match) {
                Object[] row = {
                    book.getBookId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory(),
                    book.getPublisher(),
                    book.getIsbn(),
                    String.format("%.2f", book.getPrice()),
                    book.getQuantity(),
                    book.getAvailableQuantity()
                };
                tableModel.addRow(row);
            }
        }
        
        mainFrame.setStatus("Search completed");
    }
    
    /**
     * Exports books to a file (simplified - just shows message).
     */
    private void exportBooks() {
        JOptionPane.showMessageDialog(mainFrame, 
            "Export functionality would save books to CSV/Excel file.\n" +
            "Total books: " + libraryService.getBooks().size(), 
            "Export Books", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}
