/* 
 * Purpose: All application-wide constants in one place 
 * Location: src/main/java/com/habittracker/util/Constants.java 
 */ 
 
package com.habittracker.util; 
 
public class Constants { 
     
    // Application Constants 
    public static final String APP_NAME = "Habit Tracker"; 
    public static final String APP_VERSION = "1.0.0"; 
    public static final int WINDOW_WIDTH = 1000; 
    public static final int WINDOW_HEIGHT = 700; 
    public static final int WINDOW_MIN_WIDTH = 800; 
    public static final int WINDOW_MIN_HEIGHT = 600; 
     
    // Database Constants 
    public static final String DATABASE_NAME = "habit_tracker.db"; 
    public static final String DATABASE_PATH = "database/"; 
    public static final int DATABASE_TIMEOUT = 30; // seconds 
     
    // UI Constants 
    public static final int BUTTON_HEIGHT = 40; 
    public static final int BUTTON_WIDTH = 120; 
    public static final int PADDING = 10; 
    public static final int BORDER_RADIUS = 8; 
    public static final int FONT_SIZE_TITLE = 24; 
    public static final int FONT_SIZE_HEADING = 16; 
    public static final int FONT_SIZE_BODY = 12; 
    public static final int FONT_SIZE_SMALL = 10; 
     
    // Color Constants (Dark Blue Theme) 
    // Color Constants (Clean Light Theme) 
    public static final String COLOR_PRIMARY_DARK = "#ffffff";     // White panels
    public static final String COLOR_PRIMARY_BLUE = "#3b82f6";     // Vibrant Blue for buttons
    public static final String COLOR_ACCENT_BLUE = "#60a5fa"; 
    public static final String COLOR_NEON_BLUE = "#2563eb"; 
    public static final String COLOR_TEXT_PRIMARY = "#0f172a";    // High-contrast Navy text
    public static final String COLOR_TEXT_SECONDARY = "#475569";  // Muted Slate text
    public static final String COLOR_BACKGROUND = "#f1f5f9";      // Soft Slate background
    public static final String COLOR_BORDER = "#e2e8f0";          // Subtle borders
    public static final String COLOR_SUCCESS = "#10b981"; 
    public static final String COLOR_WARNING = "#f59e0b"; 
    public static final String COLOR_DANGER = "#ef4444";          // High-visibility Error red
    public static final String COLOR_INFO = "#3b82f6"; 
     
    // Validation Constants 
    public static final int MIN_HABIT_NAME_LENGTH = 1; 
    public static final int MAX_HABIT_NAME_LENGTH = 100; 
    public static final int MAX_DESCRIPTION_LENGTH = 500; 
    public static final int MAX_NOTES_LENGTH = 500; 
     
    // Time Constants 
    public static final String TIME_FORMAT = "HH:mm"; 
    public static final String DATE_FORMAT = "dd MMM yyyy"; 
    public static final String DATETIME_FORMAT = "dd MMM yyyy HH:mm"; 
     
    // Frequency Options 
    public static final String[] FREQUENCIES = {"Daily", "Weekly", "Monthly"}; 
    public static final String[] CATEGORIES = {"General", "Health", "Productivity", "Learning", "Fitness", "Personal"}; 
     
    // Logging 
    public static final String LOG_LEVEL = "INFO"; 
    public static final String LOG_FILE = "logs/habit_tracker.log"; 
} 
