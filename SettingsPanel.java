package com.habittracker.ui.panels;

import javax.swing.*;
import java.awt.*;
import com.habittracker.ui.Colors;
import com.habittracker.ui.Theme;
import com.habittracker.ui.UIConstants;
import com.habittracker.database.SettingsDAO;
import com.habittracker.util.Logger;

public class SettingsPanel extends JPanel {
    private JCheckBox notificationsCheckbox;
    private JCheckBox backupCheckbox;
    private JComboBox<String> themeCombo;
    
    public SettingsPanel() {
        setLayout(new BorderLayout());
        setBackground(Colors.BACKGROUND);
        setBorder(UIConstants.EMPTY_BORDER_NORMAL);

        JLabel title = new JLabel("Application Settings");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Colors.TEXT_PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 15));
        formPanel.setBackground(Colors.BACKGROUND);
        
        SettingsDAO settingsDAO = null;
        try {
            settingsDAO = new SettingsDAO();
        } catch (Exception e) {
            Logger.error("Failed to load settings DBO", e);
        }

        formPanel.add(createLabel("Enable Notifications:"));
        boolean notif = settingsDAO == null || "true".equals(getSafeSetting(settingsDAO, "notif.enabled", "true"));
        notificationsCheckbox = new JCheckBox("Show desktop alerts");
        notificationsCheckbox.setBackground(Colors.BACKGROUND);
        notificationsCheckbox.setForeground(Colors.TEXT_PRIMARY);
        notificationsCheckbox.setSelected(notif);
        formPanel.add(notificationsCheckbox);

        formPanel.add(createLabel("Auto Database Backup:"));
        boolean backup = settingsDAO == null || "true".equals(getSafeSetting(settingsDAO, "backup.enabled", "true"));
        backupCheckbox = new JCheckBox("Backup daily on exit");
        backupCheckbox.setBackground(Colors.BACKGROUND);
        backupCheckbox.setForeground(Colors.TEXT_PRIMARY);
        backupCheckbox.setSelected(backup);
        formPanel.add(backupCheckbox);
        
        formPanel.add(createLabel("Theme Preference:"));
        themeCombo = new JComboBox<>(new String[] {"Dark Blue", "Light", "System Default"});
        String theme = settingsDAO != null ? getSafeSetting(settingsDAO, "ui.theme", "Dark Blue") : "Dark Blue";
        themeCombo.setSelectedItem(theme);
        formPanel.add(themeCombo);

        JButton saveBtn = new JButton("Save Preferences");
        saveBtn.setFont(Theme.FONT_BODY);
        saveBtn.setBackground(Colors.SUCCESS);
        saveBtn.setForeground(Color.WHITE);
        
        SettingsDAO finalDao = settingsDAO;
        saveBtn.addActionListener(e -> {
            if (finalDao != null) {
                try {
                    finalDao.saveSetting("notif.enabled", String.valueOf(notificationsCheckbox.isSelected()));
                    finalDao.saveSetting("backup.enabled", String.valueOf(backupCheckbox.isSelected()));
                    finalDao.saveSetting("ui.theme", themeCombo.getSelectedItem().toString());
                    JOptionPane.showMessageDialog(this, "Preferences Saved!", "Saved", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Failed to save: " + ex.getMessage());
                }
            }
        });
        
        formPanel.add(new JLabel()); // Spacer
        formPanel.add(saveBtn);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        centerPanel.setBackground(Colors.BACKGROUND);
        centerPanel.add(formPanel);

        add(centerPanel, BorderLayout.CENTER);
    }

    private String getSafeSetting(SettingsDAO dao, String key, String def) {
        try { return dao.getSetting(key, def); } 
        catch (Exception e) { return def; }
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_HEADING);
        label.setForeground(Colors.TEXT_SECONDARY);
        return label;
    }
}
