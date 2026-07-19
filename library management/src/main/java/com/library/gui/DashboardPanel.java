package com.library.gui;

import com.library.service.LibraryService;

import javax.swing.*;
import java.awt.*;

/**
 * DashboardPanel displays summary statistics and recent activity.
 * Shows cards for total books, available books, issued books, and total members.
 */
public class DashboardPanel extends JPanel {
    
    private LibraryService libraryService;
    private MainFrame mainFrame;
    
    private JLabel totalBooksLabel;
    private JLabel availableBooksLabel;
    private JLabel issuedBooksLabel;
    private JLabel totalMembersLabel;
    
    /**
     * Constructor initializes the dashboard panel.
     * @param libraryService Library service instance
     * @param mainFrame Main frame reference
     */
    public DashboardPanel(LibraryService libraryService, MainFrame mainFrame) {
        this.libraryService = libraryService;
        this.mainFrame = mainFrame;
        initializeUI();
        refreshData();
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
        
        // Create stats panel
        JPanel statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.CENTER);
        
        // Create activity panel
        JPanel activityPanel = createActivityPanel();
        add(activityPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Creates the title panel.
     * @return Title panel
     */
    private JPanel createTitlePanel() {
        JPanel panel = ThemeManager.createStyledPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JLabel titleLabel = ThemeManager.createHeaderLabel("Dashboard");
        panel.add(titleLabel, BorderLayout.WEST);
        
        return panel;
    }
    
    /**
     * Creates the statistics panel with cards.
     * @return Stats panel
     */
    private JPanel createStatsPanel() {
        JPanel panel = ThemeManager.createStyledPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        
        // Total Books Card
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(createStatCard("Total Books", "0", ThemeManager.PRIMARY_COLOR), gbc);
        
        // Available Books Card
        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(createStatCard("Available Books", "0", ThemeManager.SUCCESS_COLOR), gbc);
        
        // Issued Books Card
        gbc.gridx = 2;
        gbc.gridy = 0;
        panel.add(createStatCard("Issued Books", "0", ThemeManager.WARNING_COLOR), gbc);
        
        // Total Members Card
        gbc.gridx = 3;
        gbc.gridy = 0;
        panel.add(createStatCard("Total Members", "0", ThemeManager.ACCENT_COLOR), gbc);
        
        return panel;
    }
    
    /**
     * Creates a statistics card.
     * @param title Card title
     * @param value Card value
     * @param color Card color
     * @return Stat card panel
     */
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ThemeManager.BORDER_COLOR),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        card.setPreferredSize(new Dimension(250, 120));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(ThemeManager.NORMAL_FONT);
        titleLabel.setForeground(ThemeManager.TEXT_COLOR);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(ThemeManager.HEADER_FONT);
        valueLabel.setForeground(color);
        
        // Store reference for updating
        if (title.equals("Total Books")) {
            totalBooksLabel = valueLabel;
        } else if (title.equals("Available Books")) {
            availableBooksLabel = valueLabel;
        } else if (title.equals("Issued Books")) {
            issuedBooksLabel = valueLabel;
        } else if (title.equals("Total Members")) {
            totalMembersLabel = valueLabel;
        }
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    /**
     * Creates the recent activity panel.
     * @return Activity panel
     */
    private JPanel createActivityPanel() {
        JPanel panel = ThemeManager.createStyledPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JLabel titleLabel = ThemeManager.createStyledLabel("Recent Activity");
        titleLabel.setFont(ThemeManager.TITLE_FONT);
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JTextArea activityArea = new JTextArea(8, 50);
        activityArea.setFont(ThemeManager.NORMAL_FONT);
        activityArea.setEditable(false);
        activityArea.setBackground(Color.WHITE);
        activityArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ThemeManager.BORDER_COLOR),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        activityArea.setText("No recent activity to display.");
        
        JScrollPane scrollPane = new JScrollPane(activityArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Refreshes the dashboard data.
     */
    public void refreshData() {
        int totalBooks = libraryService.getBooks().size();
        int availableBooks = 0;
        int issuedBooks = 0;
        
        for (com.library.model.Book book : libraryService.getBooks()) {
            availableBooks += book.getAvailableQuantity();
            issuedBooks += (book.getQuantity() - book.getAvailableQuantity());
        }
        
        int totalMembers = libraryService.getMembers().size();
        
        if (totalBooksLabel != null) {
            totalBooksLabel.setText(String.valueOf(totalBooks));
        }
        if (availableBooksLabel != null) {
            availableBooksLabel.setText(String.valueOf(availableBooks));
        }
        if (issuedBooksLabel != null) {
            issuedBooksLabel.setText(String.valueOf(issuedBooks));
        }
        if (totalMembersLabel != null) {
            totalMembersLabel.setText(String.valueOf(totalMembers));
        }
    }
}
