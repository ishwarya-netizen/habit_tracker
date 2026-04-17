/*
 * Purpose: Main application window
 * Location: src/main/java/com/habittracker/ui/MainWindow.java
 */
package com.habittracker.ui;

import com.habittracker.util.Constants;
import com.habittracker.util.Logger;
import com.habittracker.ui.panels.AddHabitPanel;
import com.habittracker.ui.panels.DashboardPanel;
import com.habittracker.ui.panels.HistoryPanel;
import com.habittracker.ui.panels.SettingsPanel;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainWindow extends JFrame implements NavigationListener {

    private Sidebar sidebar;
    private JPanel mainContentPanel;
    private CardLayout cardLayout;
    
    private DashboardPanel dashboardPanel;
    private AddHabitPanel addHabitPanel;
    private HistoryPanel historyPanel;
    private SettingsPanel settingsPanel;
    
    public MainWindow() {
        initUI();
    }
    
    private void initUI() {
        Logger.info("Initializing main window...");
        
        Theme.applyTheme();
        
        setTitle(Constants.APP_NAME + " v" + Constants.APP_VERSION);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(Constants.WINDOW_MIN_WIDTH, Constants.WINDOW_MIN_HEIGHT));
        setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT));
        
        // Setting up BorderLayout for main frame
        setLayout(new BorderLayout());
        getContentPane().setBackground(Colors.BACKGROUND);
        
        // 1. Sidebar (West)
        sidebar = new Sidebar();
        sidebar.setNavigationListener(this);
        add(sidebar, BorderLayout.WEST);
        
        // 2. Header (North)
        add(createHeaderPanel(), BorderLayout.NORTH);
        
        // 3. Status Bar (South)
        add(createStatusBar(), BorderLayout.SOUTH);
        
        // 4. Main Content Area (Center)
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setBackground(Colors.BACKGROUND);
        mainContentPanel.setBorder(UIConstants.EMPTY_BORDER_NORMAL);
        
        // Initialize functional panels
        dashboardPanel = new DashboardPanel();
        addHabitPanel = new AddHabitPanel();
        historyPanel = new HistoryPanel();
        settingsPanel = new SettingsPanel();
        
        // Add them to CardLayout registry
        mainContentPanel.add(dashboardPanel, "Dashboard");
        mainContentPanel.add(addHabitPanel, "Add Habit");
        mainContentPanel.add(historyPanel, "History");
        mainContentPanel.add(settingsPanel, "Settings");
        
        add(mainContentPanel, BorderLayout.CENTER);
        
        // Show default
        cardLayout.show(mainContentPanel, "Dashboard");
        
        pack();
        setLocationRelativeTo(null); // Center on screen
    }
    
    @Override
    public void onNavigationClicked(String panelName) {
        Logger.info("Navigating to: " + panelName);
        cardLayout.show(mainContentPanel, panelName);
        
        // Refresh dynamic content when navigating
        if ("Dashboard".equals(panelName)) {
            dashboardPanel.loadHabits();
        } else if ("History".equals(panelName)) {
            historyPanel.loadHistory();
        }
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Colors.PRIMARY_DARK);
        header.setPreferredSize(UIConstants.HEADER_DIMENSION);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Colors.BORDER));
        
        JLabel title = new JLabel(Constants.APP_NAME);
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Colors.TEXT_PRIMARY);
        title.setBorder(UIConstants.EMPTY_BORDER_NORMAL);
        
        String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"));
        JLabel dateLabel = new JLabel(dateStr);
        dateLabel.setFont(Theme.FONT_HEADING);
        dateLabel.setForeground(Colors.ACCENT_BLUE);
        dateLabel.setBorder(UIConstants.EMPTY_BORDER_NORMAL);
        
        header.add(title, BorderLayout.WEST);
        header.add(dateLabel, BorderLayout.EAST);
        return header;
    }
    
    private JPanel createStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(Colors.PRIMARY_DARK);
        statusBar.setPreferredSize(UIConstants.STATUS_DIMENSION);
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Colors.BORDER));
        
        JLabel statusLabel = new JLabel(" Ready");
        statusLabel.setFont(Theme.FONT_SMALL);
        statusLabel.setForeground(Colors.TEXT_SECONDARY);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        
        statusBar.add(statusLabel, BorderLayout.WEST);
        return statusBar;
    }
}
