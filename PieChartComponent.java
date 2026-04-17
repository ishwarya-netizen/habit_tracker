package com.habittracker.ui.panels;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import com.habittracker.ui.Colors;
import com.habittracker.ui.Theme;

public class PieChartComponent extends JPanel {
    private int completed;
    private int pending;

    public PieChartComponent() {
        setBackground(Colors.BACKGROUND);
        setPreferredSize(new Dimension(300, 300));
    }

    public void updateData(int completed, int pending) {
        this.completed = completed;
        this.pending = pending;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int width = getWidth();
        int height = getHeight();
        int minSize = Math.min(width, height) - 40;
        int x = (width - minSize) / 2;
        int y = (height - minSize) / 2;
        
        int total = completed + pending;
        if (total == 0) {
            // Draw empty circle
            g2d.setColor(Colors.BORDER);
            g2d.fillOval(x, y, minSize, minSize);
            
            g2d.setColor(Colors.TEXT_SECONDARY);
            g2d.setFont(Theme.FONT_HEADING);
            FontMetrics fm = g2d.getFontMetrics();
            String msg = "No Habits Today";
            g2d.drawString(msg, (width - fm.stringWidth(msg)) / 2, height / 2);
            return;
        }

        double completedAngle = (double) completed / total * 360.0;
        
        // Draw Pending Arc (Base color)
        g2d.setColor(Colors.PRIMARY_DARK);
        g2d.fill(new Arc2D.Double(x, y, minSize, minSize, 0, 360, Arc2D.PIE));
        
        // Draw Completed Arc
        if (completed > 0) {
            g2d.setColor(Colors.SUCCESS);
            g2d.fill(new Arc2D.Double(x, y, minSize, minSize, 90, -completedAngle, Arc2D.PIE));
        }

        // Make it a donut chart
        int innerSize = (int)(minSize * 0.6);
        int innerX = x + (minSize - innerSize) / 2;
        int innerY = y + (minSize - innerSize) / 2;
        
        g2d.setColor(Colors.BACKGROUND);
        g2d.fillOval(innerX, innerY, innerSize, innerSize);

        // Draw percentage text inside
        g2d.setColor(Colors.TEXT_PRIMARY);
        g2d.setFont(Theme.FONT_TITLE);
        String pctStr = String.format("%.0f%%", (double)completed / total * 100);
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(pctStr, (width - fm.stringWidth(pctStr)) / 2, height / 2 + fm.getAscent() / 2 - 4);
        
        // Draw subtitle
        g2d.setColor(Colors.TEXT_SECONDARY);
        g2d.setFont(Theme.FONT_SMALL);
        String subStr = completed + " / " + total + " Done";
        FontMetrics fmSmall = g2d.getFontMetrics();
        g2d.drawString(subStr, (width - fmSmall.stringWidth(subStr)) / 2, height / 2 + fm.getAscent() / 2 + 15);
    }
}
