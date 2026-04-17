/* 
 * Purpose: Theme configuration
 * Location: src/main/java/com/habittracker/ui/Theme.java 
 */ 

package com.habittracker.ui;

import com.habittracker.util.Constants;
import java.awt.Font;
import javax.swing.UIManager;

public class Theme {
    
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, Constants.FONT_SIZE_TITLE);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, Constants.FONT_SIZE_HEADING);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, Constants.FONT_SIZE_BODY);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, Constants.FONT_SIZE_SMALL);
    
    public static void applyTheme() {
        UIManager.put("Panel.background", Colors.BACKGROUND);
        UIManager.put("Label.foreground", Colors.TEXT_PRIMARY);
        UIManager.put("Label.font", FONT_BODY);
        UIManager.put("Button.background", Colors.PRIMARY_BLUE);
        UIManager.put("Button.foreground", Colors.TEXT_PRIMARY);
        UIManager.put("Button.font", FONT_BODY);
        // Remove standard focus borders for a cleaner flat design
        UIManager.put("Button.focus", new java.awt.Color(0, 0, 0, 0));
        UIManager.put("ScrollBar.background", Colors.PRIMARY_DARK);
        UIManager.put("ScrollBar.thumb", Colors.BORDER);
    }
}
