package com.habittracker.ui.panels;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import com.habittracker.ui.Colors;
import com.habittracker.ui.Theme;
import com.habittracker.ui.UIConstants;
import com.habittracker.model.Habit;
import com.habittracker.model.History;
import com.habittracker.database.HabitDAO;
import com.habittracker.database.HistoryDAO;
import com.habittracker.util.Logger;

public class HistoryPanel extends JPanel {
    private JPanel listPanel;

    public HistoryPanel() {
        setLayout(new BorderLayout());
        setBackground(Colors.BACKGROUND);
        setBorder(UIConstants.EMPTY_BORDER_NORMAL);

        JLabel title = new JLabel("Habit History");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Colors.TEXT_PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.setFont(Theme.FONT_BODY);
        refreshBtn.setBackground(Colors.PRIMARY_BLUE);
        refreshBtn.setForeground(Colors.TEXT_PRIMARY);
        refreshBtn.addActionListener(e -> loadHistory());
        
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Colors.BACKGROUND);
        header.add(title, BorderLayout.WEST);
        header.add(refreshBtn, BorderLayout.EAST);
        
        add(header, BorderLayout.NORTH);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(Colors.BACKGROUND);

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Colors.BACKGROUND);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void loadHistory() {
        listPanel.removeAll();
        try {
            HabitDAO habitDAO = new HabitDAO();
            HistoryDAO historyDAO = new HistoryDAO();
            
            // Get last 30 days history just for an overview (a simple approach for demo)
            List<Habit> habits = habitDAO.findAll();
            
            boolean found = false;
            for (Habit h : habits) {
                List<History> historyEntries = historyDAO.findByHabitId(h.getId());
                if(historyEntries.isEmpty()) continue;
                
                found = true;
                JLabel hTitle = new JLabel("Track: " + h.getName());
                hTitle.setFont(Theme.FONT_HEADING);
                hTitle.setForeground(Colors.ACCENT_BLUE);
                hTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
                listPanel.add(hTitle);
                
                for (History hist : historyEntries) {
                    JPanel row = new JPanel(new BorderLayout());
                    row.setBackground(Colors.PRIMARY_DARK);
                    row.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

                    JLabel dateLbl = new JLabel(hist.getDate().toString());
                    dateLbl.setForeground(Colors.TEXT_SECONDARY);
                    
                    JLabel statusLbl = new JLabel(hist.getStatus());
                    statusLbl.setForeground("COMPLETED".equals(hist.getStatus()) ? Colors.SUCCESS : Colors.WARNING);
                    
                    row.add(dateLbl, BorderLayout.WEST);
                    row.add(statusLbl, BorderLayout.EAST);
                    
                    listPanel.add(row);
                }
                listPanel.add(Box.createRigidArea(new Dimension(0, 15)));
            }

            if (!found) {
                JLabel empty = new JLabel("No historical records yet.");
                empty.setForeground(Colors.TEXT_SECONDARY);
                empty.setFont(Theme.FONT_BODY);
                listPanel.add(empty);
            }

        } catch (Exception ex) {
            Logger.error("Failed to load history", ex);
        }
        
        listPanel.revalidate();
        listPanel.repaint();
    }
}
