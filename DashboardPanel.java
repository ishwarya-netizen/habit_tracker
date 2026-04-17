package com.habittracker.ui.panels;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.time.LocalDate;
import com.habittracker.ui.Colors;
import com.habittracker.ui.Theme;
import com.habittracker.ui.UIConstants;
import com.habittracker.model.Habit;
import com.habittracker.model.History;
import com.habittracker.model.Streak;
import com.habittracker.database.HabitDAO;
import com.habittracker.database.HistoryDAO;
import com.habittracker.database.StreakDAO;
import com.habittracker.util.Logger;

public class DashboardPanel extends JPanel {
    private JPanel listPanel;
    private PieChartComponent pieChart;

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(Colors.BACKGROUND);
        setBorder(UIConstants.EMPTY_BORDER_NORMAL);

        JLabel title = new JLabel("Today's Dashboard");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Colors.TEXT_PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.setFont(Theme.FONT_BODY);
        refreshBtn.setBackground(Colors.PRIMARY_BLUE);
        refreshBtn.setForeground(Colors.TEXT_PRIMARY);
        refreshBtn.addActionListener(e -> loadHabits());
        
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Colors.BACKGROUND);
        header.add(title, BorderLayout.WEST);
        header.add(refreshBtn, BorderLayout.EAST);
        
        add(header, BorderLayout.NORTH);

        JPanel splitPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        splitPanel.setBackground(Colors.BACKGROUND);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(Colors.BACKGROUND);

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Colors.BACKGROUND);
        
        pieChart = new PieChartComponent();
        
        splitPanel.add(scrollPane);
        splitPanel.add(pieChart);

        add(splitPanel, BorderLayout.CENTER);
    }

    public void loadHabits() {
        listPanel.removeAll();
        int completedCount = 0;
        int pendingCount = 0;

        try {
            HabitDAO habitDAO = new HabitDAO();
            HistoryDAO historyDAO = new HistoryDAO();
            StreakDAO streakDAO = new StreakDAO();
            
            List<Habit> habits = habitDAO.findAllActive();
            
            if (habits.isEmpty()) {
                JLabel empty = new JLabel("No active habits yet. Go to Add Habit!");
                empty.setForeground(Colors.TEXT_SECONDARY);
                empty.setFont(Theme.FONT_BODY);
                listPanel.add(empty);
            }

            for (Habit h : habits) {
                JPanel row = new JPanel(new BorderLayout());
                row.setBackground(Colors.PRIMARY_DARK);
                row.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0,0,1,0, Colors.BORDER),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
                ));

                JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
                titlePanel.setBackground(Colors.PRIMARY_DARK);
                
                JLabel name = new JLabel(h.getName() + " (" + h.getFrequency() + ")");
                name.setFont(Theme.FONT_HEADING);
                name.setForeground(Colors.TEXT_PRIMARY);
                titlePanel.add(name);
                
                // Load Streak
                Streak streak = streakDAO.getStreak(h.getId());
                if (streak.getCurrentStreak() > 0) {
                    JLabel streakLbl = new JLabel("  🔥 " + streak.getCurrentStreak() + " Day Streak!");
                    streakLbl.setFont(Theme.FONT_SMALL);
                    streakLbl.setForeground(Colors.WARNING);
                    titlePanel.add(streakLbl);
                }

                boolean completedToday = false;
                List<History> todayHist = historyDAO.findByDate(LocalDate.now());
                for (History hist : todayHist) {
                    if (hist.getHabitId() == h.getId() && "COMPLETED".equals(hist.getStatus())) {
                        completedToday = true;
                        break;
                    }
                }

                if (completedToday) completedCount++;
                else pendingCount++;

                JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
                actionPanel.setBackground(Colors.PRIMARY_DARK);

                JButton deleteBtn = new JButton("Delete");
                deleteBtn.setFont(Theme.FONT_BODY);
                deleteBtn.setBackground(Colors.DANGER);
                deleteBtn.setForeground(Colors.TEXT_PRIMARY);
                deleteBtn.addActionListener(e -> {
                    int confirm = JOptionPane.showConfirmDialog(this, 
                        "Are you sure you want to delete '" + h.getName() + "'?", 
                        "Delete Habit", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        try {
                            habitDAO.delete(h.getId());
                            loadHabits();
                        } catch (Exception ex) {
                            Logger.error("Failed to delete habit", ex);
                        }
                    }
                });

                JButton checkBtn = new JButton(completedToday ? "Done ✓" : "Mark Done");
                checkBtn.setFont(Theme.FONT_BODY);
                checkBtn.setEnabled(!completedToday);
                if (completedToday) {
                    checkBtn.setBackground(Colors.SUCCESS);
                    checkBtn.setForeground(Colors.TEXT_PRIMARY);
                } else {
                    checkBtn.setBackground(Colors.PRIMARY_BLUE);
                    checkBtn.setForeground(Colors.TEXT_PRIMARY);
                }
                
                checkBtn.addActionListener(e -> {
                    try {
                        History hist = new History(h.getId(), LocalDate.now(), "COMPLETED");
                        historyDAO.create(hist);
                        // Record standard strict 1-day step streak
                        streakDAO.recordCompletion(h.getId(), LocalDate.now());
                        
                        loadHabits();
                    } catch (Exception ex) {
                        Logger.error("Failed to mark done", ex);
                    }
                });

                actionPanel.add(checkBtn);
                actionPanel.add(deleteBtn);

                row.add(titlePanel, BorderLayout.WEST);
                row.add(actionPanel, BorderLayout.EAST);
                
                listPanel.add(row);
                listPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }

        } catch (Exception ex) {
            Logger.error("Failed to load dashboard habits", ex);
        }
        
        pieChart.updateData(completedCount, pendingCount);
        
        listPanel.revalidate();
        listPanel.repaint();
    }
}
