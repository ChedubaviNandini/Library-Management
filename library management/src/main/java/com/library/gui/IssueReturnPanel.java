package com.library.gui;

import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Person;
import com.library.service.LibraryService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * IssueReturnPanel handles book issue and return operations.
 * Provides dropdowns for member and book selection with validation.
 */
public class IssueReturnPanel extends JPanel {
    
    private LibraryService libraryService;
    private MainFrame mainFrame;
    
    private JComboBox<String> memberCombo;
    private JComboBox<String> bookCombo;
    private JButton actionButton;
    private JLabel titleLabel;
    private boolean isIssueMode;
    
    /**
     * Constructor initializes the issue/return panel.
     * @param libraryService Library service instance
     * @param mainFrame Main frame reference
     */
    public IssueReturnPanel(LibraryService libraryService, MainFrame mainFrame) {
        this.libraryService = libraryService;
        this.mainFrame = mainFrame;
        this.isIssueMode = true;
        initializeUI();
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
        
        // Create form panel
        JPanel formPanel = createFormPanel();
        add(formPanel, BorderLayout.CENTER);
    }
    
    /**
     * Creates the title panel.
     * @return Title panel
     */
    private JPanel createTitlePanel() {
        JPanel panel = ThemeManager.createStyledPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        titleLabel = ThemeManager.createHeaderLabel("Issue Book");
        panel.add(titleLabel, BorderLayout.WEST);
        
        return panel;
    }
    
    /**
     * Creates the form panel with dropdowns and action button.
     * @return Form panel
     */
    private JPanel createFormPanel() {
        JPanel panel = ThemeManager.createStyledPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Member selection
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Select Member:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        memberCombo = new JComboBox<>();
        memberCombo.setFont(ThemeManager.NORMAL_FONT);
        populateMemberCombo();
        panel.add(memberCombo, gbc);
        
        // Book selection
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Select Book:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        bookCombo = new JComboBox<>();
        bookCombo.setFont(ThemeManager.NORMAL_FONT);
        populateBookCombo();
        panel.add(bookCombo, gbc);
        
        // Action button
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        actionButton = ThemeManager.createStyledButton("Issue Book");
        actionButton.setPreferredSize(new Dimension(200, 40));
        actionButton.addActionListener(e -> performAction());
        panel.add(actionButton, gbc);
        
        return panel;
    }
    
    /**
     * Populates the member dropdown with regular members only.
     */
    private void populateMemberCombo() {
        memberCombo.removeAllItems();
        memberCombo.addItem("-- Select Member --");
        
        for (Person person : libraryService.getMembers()) {
            if (person instanceof Member) {
                Member member = (Member) person;
                memberCombo.addItem(member.getId() + " - " + member.getName());
            }
        }
    }
    
    /**
     * Populates the book dropdown.
     */
    private void populateBookCombo() {
        bookCombo.removeAllItems();
        bookCombo.addItem("-- Select Book --");
        
        if (isIssueMode) {
            // Show only available books
            for (Book book : libraryService.getBooks()) {
                if (book.getAvailableQuantity() > 0) {
                    bookCombo.addItem(book.getBookId() + " - " + book.getTitle() + " (" + book.getAvailableQuantity() + " available)");
                }
            }
        } else {
            // Show issued books
            for (Book book : libraryService.getBooks()) {
                if (book.getAvailableQuantity() < book.getQuantity()) {
                    bookCombo.addItem(book.getBookId() + " - " + book.getTitle() + " (" + (book.getQuantity() - book.getAvailableQuantity()) + " issued)");
                }
            }
        }
    }
    
    /**
     * Sets the panel to issue mode.
     */
    public void setIssueMode() {
        isIssueMode = true;
        titleLabel.setText("Issue Book");
        actionButton.setText("Issue Book");
        actionButton.setBackground(ThemeManager.PRIMARY_COLOR);
        populateMemberCombo();
        populateBookCombo();
        mainFrame.setStatus("Issue Book Mode");
    }
    
    /**
     * Sets the panel to return mode.
     */
    public void setReturnMode() {
        isIssueMode = false;
        titleLabel.setText("Return Book");
        actionButton.setText("Return Book");
        actionButton.setBackground(ThemeManager.SUCCESS_COLOR);
        populateMemberCombo();
        populateBookCombo();
        mainFrame.setStatus("Return Book Mode");
    }
    
    /**
     * Performs the issue or return action.
     */
    private void performAction() {
        String memberSelection = (String) memberCombo.getSelectedItem();
        String bookSelection = (String) bookCombo.getSelectedItem();
        
        if (memberSelection == null || memberSelection.equals("-- Select Member --")) {
            JOptionPane.showMessageDialog(this, "Please select a member.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (bookSelection == null || bookSelection.equals("-- Select Book --")) {
            JOptionPane.showMessageDialog(this, "Please select a book.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Extract IDs
        String memberId = memberSelection.split(" - ")[0];
        String bookId = bookSelection.split(" - ")[0];
        
        // Find member and book
        Person person = libraryService.getMembers().stream()
            .filter(p -> p.getId().equals(memberId) && p instanceof Member)
            .findFirst()
            .orElse(null);
        
        Book book = libraryService.search(bookId);
        
        if (person == null || !(person instanceof Member)) {
            JOptionPane.showMessageDialog(this, "Member not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (book == null) {
            JOptionPane.showMessageDialog(this, "Book not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Member member = (Member) person;
        
        if (isIssueMode) {
            // Issue book
            if (book.issue()) {
                member.addIssuedBook(bookId);
                libraryService.saveData();
                JOptionPane.showMessageDialog(this, 
                    "Book issued successfully to " + member.getName() + "!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                populateBookCombo();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to issue book. Book may not be available.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            // Return book
            if (book.returnBook()) {
                member.removeIssuedBook(bookId);
                libraryService.saveData();
                JOptionPane.showMessageDialog(this, 
                    "Book returned successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                populateBookCombo();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to return book.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        mainFrame.setStatus(isIssueMode ? "Book issued" : "Book returned");
    }
}
