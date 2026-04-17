package com.habittracker.ui.panels;

import javax.swing.*;
import java.awt.*;
import com.habittracker.ui.Colors;
import com.habittracker.ui.Theme;
import com.habittracker.ui.UIConstants;
import com.habittracker.model.Habit;
import com.habittracker.database.HabitDAO;
import com.habittracker.util.Constants;
import com.habittracker.util.Logger;

public class AddHabitPanel extends JPanel {
    private JTextField nameField;
    private JTextArea descField;
    private JComboBox<String> categoryCombo;
    private JComboBox<String> freqCombo;

    public AddHabitPanel() {
        setLayout(new BorderLayout());
        setBackground(Colors.BACKGROUND);
        setBorder(UIConstants.EMPTY_BORDER_NORMAL);

        JLabel title = new JLabel("Add New Habit");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Colors.TEXT_PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBackground(Colors.BACKGROUND);

        formPanel.add(createLabel("Habit Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(createLabel("Description:"));
        descField = new JTextArea(3, 20);
        formPanel.add(new JScrollPane(descField));

        formPanel.add(createLabel("Category:"));
        categoryCombo = new JComboBox<>(Constants.CATEGORIES);
        formPanel.add(categoryCombo);

        formPanel.add(createLabel("Frequency:"));
        freqCombo = new JComboBox<>(Constants.FREQUENCIES);
        formPanel.add(freqCombo);

        JButton saveBtn = new JButton("Save Habit");
        saveBtn.setFont(Theme.FONT_BODY);
        saveBtn.setBackground(Colors.PRIMARY_BLUE);
        saveBtn.setForeground(Colors.TEXT_PRIMARY);
        saveBtn.addActionListener(e -> saveHabit());
        formPanel.add(new JLabel()); // Spacer
        formPanel.add(saveBtn);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        centerPanel.setBackground(Colors.BACKGROUND);
        centerPanel.add(formPanel);

        add(centerPanel, BorderLayout.CENTER);
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_HEADING);
        label.setForeground(Colors.TEXT_SECONDARY);
        return label;
    }

    private void saveHabit() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Habit habit = new Habit(name, freqCombo.getSelectedItem().toString());
        habit.setDescription(descField.getText().trim());
        habit.setCategory(categoryCombo.getSelectedItem().toString());
        habit.setColor(Constants.COLOR_ACCENT_BLUE);
        habit.setActive(true);

        try {
            HabitDAO dao = new HabitDAO();
            dao.create(habit);
            JOptionPane.showMessageDialog(this, "Habit saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            nameField.setText("");
            descField.setText("");
        } catch (Exception ex) {
            Logger.error("Failed to save habit", ex);
            JOptionPane.showMessageDialog(this, "Error saving habit: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
