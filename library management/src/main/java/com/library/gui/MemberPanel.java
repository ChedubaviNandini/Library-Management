package com.library.gui;

import com.library.model.Member;
import com.library.model.Person;
import com.library.service.LibraryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * MemberPanel displays and manages members in a JTable.
 * Provides functionality to add, edit, delete, and search members.
 */
public class MemberPanel extends JPanel {
    
    private LibraryService libraryService;
    private MainFrame mainFrame;
    
    private JTable memberTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    /**
     * Constructor initializes the member panel.
     * @param libraryService Library service instance
     * @param mainFrame Main frame reference
     */
    public MemberPanel(LibraryService libraryService, MainFrame mainFrame) {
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
        
        JLabel titleLabel = ThemeManager.createHeaderLabel("Members Management");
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
        
        JButton addButton = ThemeManager.createStyledButton("Add Member");
        addButton.addActionListener(e -> addMember());
        buttonPanel.add(addButton);
        
        JButton editButton = ThemeManager.createStyledButton("Edit Member");
        editButton.addActionListener(e -> editMember());
        buttonPanel.add(editButton);
        
        JButton deleteButton = ThemeManager.createStyledButton("Delete Member");
        deleteButton.setBackground(ThemeManager.ACCENT_COLOR);
        deleteButton.addActionListener(e -> deleteMember());
        buttonPanel.add(deleteButton);
        
        JButton refreshButton = ThemeManager.createStyledButton("Refresh");
        refreshButton.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshButton);
        
        panel.add(buttonPanel, BorderLayout.WEST);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setBackground(ThemeManager.PANEL_COLOR);
        
        searchPanel.add(ThemeManager.createStyledLabel("Search by Name:"));
        
        searchField = ThemeManager.createStyledTextField(20);
        searchPanel.add(searchField);
        
        JButton searchButton = ThemeManager.createStyledButton("Search");
        searchButton.addActionListener(e -> searchMembers());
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
        String[] columnNames = {"ID", "Name", "Phone", "Email", "Type", "Books Issued"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        // Create table
        memberTable = new JTable(tableModel);
        memberTable.setFont(ThemeManager.NORMAL_FONT);
        memberTable.setRowHeight(25);
        memberTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        memberTable.getTableHeader().setFont(ThemeManager.TITLE_FONT);
        
        // Add double-click listener for editing
        memberTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    editMember();
                }
            }
        });
        
        // Create scroll pane
        JScrollPane scrollPane = new JScrollPane(memberTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeManager.BORDER_COLOR));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Refreshes the table with current member data.
     */
    public void refreshTable() {
        tableModel.setRowCount(0);
        
        for (Person person : libraryService.getMembers()) {
            if (person instanceof Member) {
                Member member = (Member) person;
                Object[] row = {
                    member.getId(),
                    member.getName(),
                    member.getPhone(),
                    member.getEmail(),
                    member.getMembershipType(),
                    member.getIssuedBooks().size()
                };
                tableModel.addRow(row);
            }
        }
        
        mainFrame.setStatus("Members table refreshed");
    }
    
    /**
     * Opens dialog to add a new member.
     */
    private void addMember() {
        MemberDialog dialog = new MemberDialog(mainFrame, "Add Member", null);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            Member member = dialog.getMember();
            libraryService.getMembers().add(member);
            libraryService.saveData();
            refreshTable();
            JOptionPane.showMessageDialog(mainFrame, "Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Opens dialog to edit selected member.
     */
    private void editMember() {
        int selectedRow = memberTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(mainFrame, "Please select a member to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String memberId = (String) tableModel.getValueAt(selectedRow, 0);
        Person person = libraryService.getMembers().stream()
            .filter(p -> p.getId().equals(memberId) && p instanceof Member)
            .findFirst()
            .orElse(null);
        
        if (person instanceof Member) {
            Member member = (Member) person;
            MemberDialog dialog = new MemberDialog(mainFrame, "Edit Member", member);
            dialog.setVisible(true);
            
            if (dialog.isConfirmed()) {
                Member updatedMember = dialog.getMember();
                int index = libraryService.getMembers().indexOf(member);
                libraryService.getMembers().set(index, updatedMember);
                libraryService.saveData();
                refreshTable();
                JOptionPane.showMessageDialog(mainFrame, "Member updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    /**
     * Deletes the selected member.
     */
    private void deleteMember() {
        int selectedRow = memberTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(mainFrame, "Please select a member to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String memberId = (String) tableModel.getValueAt(selectedRow, 0);
        Person person = libraryService.getMembers().stream()
            .filter(p -> p.getId().equals(memberId))
            .findFirst()
            .orElse(null);
        
        if (person != null) {
            int option = JOptionPane.showConfirmDialog(mainFrame, 
                "Are you sure you want to delete this member?", 
                "Confirm Delete", 
                JOptionPane.YES_NO_OPTION);
            
            if (option == JOptionPane.YES_OPTION) {
                libraryService.getMembers().remove(person);
                libraryService.saveData();
                refreshTable();
                JOptionPane.showMessageDialog(mainFrame, "Member deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    /**
     * Searches members by name.
     */
    private void searchMembers() {
        String searchText = searchField.getText().trim();
        
        if (searchText.isEmpty()) {
            refreshTable();
            return;
        }
        
        tableModel.setRowCount(0);
        
        for (Person person : libraryService.getMembers()) {
            if (person instanceof Member) {
                Member member = (Member) person;
                if (member.getName().toLowerCase().contains(searchText.toLowerCase())) {
                    Object[] row = {
                        member.getId(),
                        member.getName(),
                        member.getPhone(),
                        member.getEmail(),
                        member.getMembershipType(),
                        member.getIssuedBooks().size()
                    };
                    tableModel.addRow(row);
                }
            }
        }
        
        mainFrame.setStatus("Search completed");
    }
}
