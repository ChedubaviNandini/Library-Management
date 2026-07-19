package com.library.gui;

import javax.swing.*;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;
import java.awt.*;

/**
 * ThemeManager class handles the look and feel for the application.
 * Sets up modern UI themes and color schemes.
 */
public class ThemeManager {
    
    public static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    public static final Color SECONDARY_COLOR = new Color(52, 152, 219);
    public static final Color ACCENT_COLOR = new Color(231, 76, 60);
    public static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    public static final Color WARNING_COLOR = new Color(241, 196, 15);
    public static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    public static final Color PANEL_COLOR = new Color(255, 255, 255);
    public static final Color TEXT_COLOR = new Color(44, 62, 80);
    public static final Color BORDER_COLOR = new Color(189, 195, 199);
    
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    
    /**
     * Sets up the look and feel for the application.
     * Tries to use FlatLaf if available, otherwise falls back to Nimbus.
     */
    public static void setupLookAndFeel() {
        try {
            // Try to use FlatLaf if available
            try {
                UIManager.setLookAndFeel("com.formdev.flatlaf.FlatLightLaf");
            } catch (ClassNotFoundException e) {
                // Fall back to Nimbus
                UIManager.setLookAndFeel(new NimbusLookAndFeel());
            }
            
            // Customize UI colors
            customizeUI();
            
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(new NimbusLookAndFeel());
                customizeUI();
            } catch (Exception ex) {
                // Use system default as last resort
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception exc) {
                    // Use default
                }
            }
        }
    }
    
    /**
     * Customizes UI components with our color scheme.
     */
    private static void customizeUI() {
        UIManager.put("Panel.background", PANEL_COLOR);
        UIManager.put("Panel.foreground", TEXT_COLOR);
        UIManager.put("Button.background", PRIMARY_COLOR);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.focus", PRIMARY_COLOR);
        UIManager.put("Button.arc", 10);
        UIManager.put("Table.background", PANEL_COLOR);
        UIManager.put("Table.foreground", TEXT_COLOR);
        UIManager.put("Table.selectionBackground", SECONDARY_COLOR);
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("TableHeader.background", PRIMARY_COLOR);
        UIManager.put("TableHeader.foreground", Color.WHITE);
        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("TextField.foreground", TEXT_COLOR);
        UIManager.put("TextArea.background", Color.WHITE);
        UIManager.put("TextArea.foreground", TEXT_COLOR);
        UIManager.put("Label.foreground", TEXT_COLOR);
        UIManager.put("TitledBorder.titleColor", PRIMARY_COLOR);
        UIManager.put("MenuBar.background", PRIMARY_COLOR);
        UIManager.put("MenuBar.foreground", Color.WHITE);
        UIManager.put("Menu.background", PRIMARY_COLOR);
        UIManager.put("Menu.foreground", Color.WHITE);
        UIManager.put("MenuItem.background", PANEL_COLOR);
        UIManager.put("MenuItem.foreground", TEXT_COLOR);
        UIManager.put("ToolBar.background", PANEL_COLOR);
        UIManager.put("ToolBar.foreground", TEXT_COLOR);
        UIManager.put("ScrollBar.thumb", SECONDARY_COLOR);
        UIManager.put("ScrollBar.track", BACKGROUND_COLOR);
    }
    
    /**
     * Creates a styled button with rounded corners.
     * @param text Button text
     * @return Styled JButton
     */
    public static JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(NORMAL_FONT);
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(120, 35));
        return button;
    }
    
    /**
     * Creates a styled button with custom color.
     * @param text Button text
     * @param color Button color
     * @return Styled JButton
     */
    public static JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(NORMAL_FONT);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(120, 35));
        return button;
    }
    
    /**
     * Creates a styled label.
     * @param text Label text
     * @return Styled JLabel
     */
    public static JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(NORMAL_FONT);
        label.setForeground(TEXT_COLOR);
        return label;
    }
    
    /**
     * Creates a styled header label.
     * @param text Label text
     * @return Styled JLabel
     */
    public static JLabel createHeaderLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(HEADER_FONT);
        label.setForeground(PRIMARY_COLOR);
        return label;
    }
    
    /**
     * Creates a styled text field.
     * @param columns Number of columns
     * @return Styled JTextField
     */
    public static JTextField createStyledTextField(int columns) {
        JTextField textField = new JTextField(columns);
        textField.setFont(NORMAL_FONT);
        textField.setForeground(TEXT_COLOR);
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        return textField;
    }
    
    /**
     * Creates a styled panel.
     * @return Styled JPanel
     */
    public static JPanel createStyledPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL_COLOR);
        return panel;
    }
    
    /**
     * Creates a styled panel with custom background.
     * @param color Background color
     * @return Styled JPanel
     */
    public static JPanel createStyledPanel(Color color) {
        JPanel panel = new JPanel();
        panel.setBackground(color);
        return panel;
    }
}
