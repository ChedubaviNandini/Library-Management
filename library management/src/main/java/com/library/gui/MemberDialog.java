package com.library.gui;

import com.library.model.Member;
import com.library.util.InputValidator;

import javax.swing.*;
import java.awt.*;

/**
 * MemberDialog is a modal dialog for adding or editing members.
 * Provides form fields for all member properties with validation.
 */
public class MemberDialog extends JDialog {
    
    private JTextField memberIdField;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JComboBox<String> membershipTypeCombo;
    
    private boolean confirmed;
    private Member member;
    private boolean isEditMode;
    
    /**
     * Constructor for adding a new member.
     * @param parent Parent frame
     * @param title Dialog title
     */
    public MemberDialog(JFrame parent, String title) {
        this(parent, title, null);
    }
    
    /**
     * Constructor for editing an existing member.
     * @param parent Parent frame
     * @param title Dialog title
     * @param member Member to edit (null for add mode)
     */
    public MemberDialog(JFrame parent, String title, Member member) {
        super(parent, title, true);
        this.member = member;
        this.isEditMode = (member != null);
        initializeUI();
        
        if (isEditMode) {
            populateFields();
            memberIdField.setEditable(false);
        }
    }
    
    /**
     * Initializes the user interface components.
     */
    private void initializeUI() {
        setSize(450, 350);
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
        
        // Member ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Member ID:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        memberIdField = ThemeManager.createStyledTextField(20);
        panel.add(memberIdField, gbc);
        
        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Name:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        nameField = ThemeManager.createStyledTextField(20);
        panel.add(nameField, gbc);
        
        // Phone
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Phone:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        phoneField = ThemeManager.createStyledTextField(20);
        panel.add(phoneField, gbc);
        
        // Email
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Email:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        emailField = ThemeManager.createStyledTextField(20);
        panel.add(emailField, gbc);
        
        // Membership Type
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        panel.add(ThemeManager.createStyledLabel("Membership Type:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1;
        membershipTypeCombo = new JComboBox<>(new String[]{"Regular", "Premium"});
        membershipTypeCombo.setFont(ThemeManager.NORMAL_FONT);
        panel.add(membershipTypeCombo, gbc);
        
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
        saveButton.addActionListener(e -> saveMember());
        panel.add(saveButton);
        
        JButton cancelButton = ThemeManager.createStyledButton("Cancel", ThemeManager.ACCENT_COLOR);
        cancelButton.addActionListener(e -> cancel());
        panel.add(cancelButton);
        
        return panel;
    }
    
    /**
     * Populates fields with existing member data.
     */
    private void populateFields() {
        if (member != null) {
            memberIdField.setText(member.getId());
            nameField.setText(member.getName());
            phoneField.setText(member.getPhone());
            emailField.setText(member.getEmail());
            membershipTypeCombo.setSelectedItem(member.getMembershipType());
        }
    }
    
    /**
     * Validates and saves the member.
     */
    private void saveMember() {
        // Validate all fields
        String memberId = memberIdField.getText().trim();
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String membershipType = (String) membershipTypeCombo.getSelectedItem();
        
        // Validation
        if (!InputValidator.isValidMemberId(memberId)) {
            JOptionPane.showMessageDialog(this, "Invalid Member ID! Must be alphanumeric.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!InputValidator.isValidPhone(phone)) {
            JOptionPane.showMessageDialog(this, "Invalid phone number! Must be exactly 10 digits.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!InputValidator.isValidEmail(email)) {
            JOptionPane.showMessageDialog(this, "Invalid email format!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Create or update member
        if (isEditMode) {
            member.setName(name);
            member.setPhone(phone);
            member.setEmail(email);
            member.setMembershipType(membershipType);
        } else {
            member = new Member(memberId, name, phone, email, membershipType);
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
     * Returns the member object.
     * @return Member object
     */
    public Member getMember() {
        return member;
    }
}
