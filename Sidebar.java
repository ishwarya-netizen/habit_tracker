/* 
 * Purpose: Application Navigation Sidebar
 * Location: src/main/java/com/habittracker/ui/Sidebar.java 
 */ 
package com.habittracker.ui;

import javax.swing.*;
import java.awt.*;

public class Sidebar extends JPanel {

    private JButton dashboardBtn;
    private JButton addHabitBtn;
    private JButton historyBtn;
    private JButton settingsBtn;
    private NavigationListener navListener;

    public Sidebar() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Colors.PRIMARY_DARK);
        setPreferredSize(UIConstants.SIDEBAR_DIMENSION);
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Colors.BORDER));
        
        // Logo or App Title area
        JLabel titleLabel = new JLabel("Habit Tracker");
        titleLabel.setFont(Theme.FONT_TITLE);
        titleLabel.setForeground(Colors.NEON_BLUE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        
        add(titleLabel);
        add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Navigation Buttons
        dashboardBtn = createNavButton("Dashboard");
        addHabitBtn = createNavButton("Add Habit");
        historyBtn = createNavButton("History");
        settingsBtn = createNavButton("Settings");
        
        add(dashboardBtn);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(addHabitBtn);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(historyBtn);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(settingsBtn);
        
        add(Box.createVerticalGlue()); // Push buttons up to top
        
        // Highlight default menu option
        setButtonActive(dashboardBtn, true);
    }
    
    public void setNavigationListener(NavigationListener listener) {
        this.navListener = listener;
    }
    
    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_HEADING);
        btn.setForeground(Colors.TEXT_SECONDARY);
        btn.setBackground(Colors.PRIMARY_DARK); // flat look
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 45));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect for nicer aesthetic
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (btn.getBackground().equals(Colors.PRIMARY_DARK)) {
                    btn.setForeground(Colors.TEXT_PRIMARY);
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (btn.getBackground().equals(Colors.PRIMARY_DARK)) {
                    btn.setForeground(Colors.TEXT_SECONDARY);
                }
            }
        });
        
        btn.addActionListener(e -> {
            setButtonActive(btn, true);
            if (navListener != null) {
                navListener.onNavigationClicked(text);
            }
        });
        
        return btn;
    }
    
    private void setButtonActive(JButton activeBtn, boolean active) {
        JButton[] btns = {dashboardBtn, addHabitBtn, historyBtn, settingsBtn};
        for (JButton btn : btns) {
            btn.setBackground(Colors.PRIMARY_DARK);
            btn.setForeground(Colors.TEXT_SECONDARY);
        }
        if (active) {
            activeBtn.setBackground(Colors.PRIMARY_BLUE);
            activeBtn.setForeground(Colors.TEXT_PRIMARY);
        }
    }
}
