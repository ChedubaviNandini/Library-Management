package com.library.gui;

import com.library.service.LibraryService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * MainFrame is the main application window for the Library Management System GUI.
 * It contains the sidebar navigation, menu bar, toolbar, and status bar.
 * The main content area displays different panels based on user selection.
 */
public class MainFrame extends JFrame {
    
    private LibraryService libraryService;
    private JPanel mainPanel;
    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private JLabel statusLabel;
    private JLabel timeLabel;
    private DashboardPanel dashboardPanel;
    private BookPanel bookPanel;
    private MemberPanel memberPanel;
    private IssueReturnPanel issueReturnPanel;
    private ReportPanel reportPanel;
    
    private JButton currentNavButton;
    
    /**
     * Constructor initializes the main frame.
     */
    public MainFrame() {
        libraryService = new LibraryService();
        initializeUI();
    }
    
    /**
     * Initializes the user interface components.
     */
    private void initializeUI() {
        setTitle("Library Management System");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Create main panel with BorderLayout
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(ThemeManager.BACKGROUND_COLOR);
        
        // Create sidebar
        createSidebar();
        
        // Create content panel
        createContentPanel();
        
        // Create menu bar
        createMenuBar();
        
        // Create toolbar
        createToolBar();
        
        // Create status bar
        createStatusBar();
        
        // Add panels to main panel
        mainPanel.add(sidebarPanel, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
        
        // Initialize all panels
        initializePanels();
        
        // Show dashboard by default
        showDashboard();
        
        // Start clock timer
        startClockTimer();
    }
    
    /**
     * Creates the sidebar navigation panel.
     */
    private void createSidebar() {
        sidebarPanel = ThemeManager.createStyledPanel(ThemeManager.PRIMARY_COLOR);
        sidebarPanel.setPreferredSize(new Dimension(200, getHeight()));
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        
        // Add title
        JLabel titleLabel = new JLabel("Library System");
        titleLabel.setFont(ThemeManager.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        sidebarPanel.add(titleLabel);
        
        sidebarPanel.add(Box.createVerticalStrut(10));
        
        // Add navigation buttons
        addNavButton("Dashboard", e -> showDashboard());
        addNavButton("Books", e -> showBooks());
        addNavButton("Members", e -> showMembers());
        addNavButton("Issue Book", e -> showIssueBook());
        addNavButton("Return Book", e -> showReturnBook());
        addNavButton("Reports", e -> showReports());
        
        sidebarPanel.add(Box.createVerticalGlue());
        
        // Add exit button
        JButton exitButton = createNavButton("Exit");
        exitButton.setBackground(ThemeManager.ACCENT_COLOR);
        exitButton.addActionListener(e -> exitApplication());
        sidebarPanel.add(exitButton);
        
        sidebarPanel.add(Box.createVerticalStrut(20));
    }
    
    /**
     * Adds a navigation button to the sidebar.
     * @param text Button text
     * @param action Action listener
     */
    private void addNavButton(String text, ActionListener action) {
        JButton button = createNavButton(text);
        button.addActionListener(action);
        sidebarPanel.add(button);
        sidebarPanel.add(Box.createVerticalStrut(5));
    }
    
    /**
     * Creates a styled navigation button.
     * @param text Button text
     * @return Styled JButton
     */
    private JButton createNavButton(String text) {
        JButton button = new JButton(text);
        button.setFont(ThemeManager.NORMAL_FONT);
        button.setBackground(new Color(52, 152, 219));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setMaximumSize(new Dimension(180, 40));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }
    
    /**
     * Creates the main content panel.
     */
    private void createContentPanel() {
        contentPanel = ThemeManager.createStyledPanel();
        contentPanel.setLayout(new BorderLayout());
    }
    
    /**
     * Creates the menu bar.
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setFont(ThemeManager.NORMAL_FONT);
        
        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(e -> saveData());
        fileMenu.add(saveItem);
        
        JMenuItem loadItem = new JMenuItem("Load");
        loadItem.addActionListener(e -> loadData());
        fileMenu.add(loadItem);
        
        fileMenu.addSeparator();
        
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> exitApplication());
        fileMenu.add(exitItem);
        
        menuBar.add(fileMenu);
        
        // Edit menu
        JMenu editMenu = new JMenu("Edit");
        editMenu.setFont(ThemeManager.NORMAL_FONT);
        
        JMenuItem refreshItem = new JMenuItem("Refresh");
        refreshItem.addActionListener(e -> refreshCurrentPanel());
        editMenu.add(refreshItem);
        
        menuBar.add(editMenu);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        helpMenu.setFont(ThemeManager.NORMAL_FONT);
        
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);
        
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    /**
     * Creates the toolbar.
     */
    private void createToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBackground(ThemeManager.PANEL_COLOR);
        
        JButton saveButton = ThemeManager.createStyledButton("Save");
        saveButton.addActionListener(e -> saveData());
        toolBar.add(saveButton);
        
        toolBar.addSeparator();
        
        JButton refreshButton = ThemeManager.createStyledButton("Refresh");
        refreshButton.addActionListener(e -> refreshCurrentPanel());
        toolBar.add(refreshButton);
        
        toolBar.addSeparator();
        
        JButton aboutButton = ThemeManager.createStyledButton("About");
        aboutButton.addActionListener(e -> showAboutDialog());
        toolBar.add(aboutButton);
        
        mainPanel.add(toolBar, BorderLayout.NORTH);
    }
    
    /**
     * Creates the status bar.
     */
    private void createStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(ThemeManager.PRIMARY_COLOR);
        statusBar.setPreferredSize(new Dimension(getWidth(), 25));
        
        statusLabel = new JLabel("Ready");
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(ThemeManager.SMALL_FONT);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        
        timeLabel = new JLabel();
        timeLabel.setForeground(Color.WHITE);
        timeLabel.setFont(ThemeManager.SMALL_FONT);
        timeLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        
        statusBar.add(statusLabel, BorderLayout.WEST);
        statusBar.add(timeLabel, BorderLayout.EAST);
        
        mainPanel.add(statusBar, BorderLayout.SOUTH);
    }
    
    /**
     * Initializes all panels.
     */
    private void initializePanels() {
        dashboardPanel = new DashboardPanel(libraryService, this);
        bookPanel = new BookPanel(libraryService, this);
        memberPanel = new MemberPanel(libraryService, this);
        issueReturnPanel = new IssueReturnPanel(libraryService, this);
        reportPanel = new ReportPanel(libraryService, this);
    }
    
    /**
     * Shows the dashboard panel.
     */
    public void showDashboard() {
        switchPanel(dashboardPanel);
        highlightNavButton("Dashboard");
        setStatus("Dashboard");
    }
    
    /**
     * Shows the books panel.
     */
    public void showBooks() {
        bookPanel.refreshTable();
        switchPanel(bookPanel);
        highlightNavButton("Books");
        setStatus("Books Management");
    }
    
    /**
     * Shows the members panel.
     */
    public void showMembers() {
        memberPanel.refreshTable();
        switchPanel(memberPanel);
        highlightNavButton("Members");
        setStatus("Members Management");
    }
    
    /**
     * Shows the issue book panel.
     */
    public void showIssueBook() {
        issueReturnPanel.setIssueMode();
        switchPanel(issueReturnPanel);
        highlightNavButton("Issue Book");
        setStatus("Issue Book");
    }
    
    /**
     * Shows the return book panel.
     */
    public void showReturnBook() {
        issueReturnPanel.setReturnMode();
        switchPanel(issueReturnPanel);
        highlightNavButton("Return Book");
        setStatus("Return Book");
    }
    
    /**
     * Shows the reports panel.
     */
    public void showReports() {
        reportPanel.refreshReport();
        switchPanel(reportPanel);
        highlightNavButton("Reports");
        setStatus("Reports");
    }
    
    /**
     * Switches the content panel to the specified panel.
     * @param panel Panel to display
     */
    private void switchPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    /**
     * Highlights the navigation button.
     * @param buttonText Button text to highlight
     */
    private void highlightNavButton(String buttonText) {
        // Reset all buttons
        for (Component comp : sidebarPanel.getComponents()) {
            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                if (!button.getText().equals("Exit")) {
                    button.setBackground(new Color(52, 152, 219));
                }
            }
        }
        
        // Highlight selected button
        for (Component comp : sidebarPanel.getComponents()) {
            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                if (button.getText().equals(buttonText)) {
                    button.setBackground(ThemeManager.SECONDARY_COLOR);
                    currentNavButton = button;
                    break;
                }
            }
        }
    }
    
    /**
     * Saves the data.
     */
    private void saveData() {
        libraryService.saveData();
        setStatus("Data saved successfully");
        JOptionPane.showMessageDialog(this, "Data saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Loads the data.
     */
    private void loadData() {
        libraryService = new LibraryService();
        refreshCurrentPanel();
        setStatus("Data loaded successfully");
        JOptionPane.showMessageDialog(this, "Data loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Refreshes the current panel.
     */
    private void refreshCurrentPanel() {
        if (currentNavButton != null) {
            String buttonText = currentNavButton.getText();
            switch (buttonText) {
                case "Dashboard":
                    dashboardPanel.refreshData();
                    break;
                case "Books":
                    bookPanel.refreshTable();
                    break;
                case "Members":
                    memberPanel.refreshTable();
                    break;
                case "Issue Book":
                    issueReturnPanel.setIssueMode();
                    break;
                case "Return Book":
                    issueReturnPanel.setReturnMode();
                    break;
                case "Reports":
                    reportPanel.refreshReport();
                    break;
            }
        }
        setStatus("Refreshed");
    }
    
    /**
     * Shows the about dialog.
     */
    private void showAboutDialog() {
        AboutDialog aboutDialog = new AboutDialog(this);
        aboutDialog.setVisible(true);
    }
    
    /**
     * Exits the application.
     */
    private void exitApplication() {
        int option = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to exit? Data will be saved automatically.", 
            "Exit", 
            JOptionPane.YES_NO_OPTION);
        
        if (option == JOptionPane.YES_OPTION) {
            libraryService.saveData();
            dispose();
            System.exit(0);
        }
    }
    
    /**
     * Sets the status message.
     * @param message Status message
     */
    public void setStatus(String message) {
        statusLabel.setText(message);
    }
    
    /**
     * Starts the clock timer for the status bar.
     */
    private void startClockTimer() {
        Timer timer = new Timer(1000, e -> {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            timeLabel.setText(now.format(formatter));
        });
        timer.start();
    }
    
    /**
     * Main method to launch the application.
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Set up look and feel
        ThemeManager.setupLookAndFeel();
        
        // Create and show the frame
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
