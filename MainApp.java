/* 
 * Purpose: Application entry point 
 * Location: src/main/java/com/habittracker/MainApp.java 
 *  
 * This is the main class to run the application. 
 * Execute: java com.habittracker.MainApp 
 */ 
 
package com.habittracker; 
 
import com.habittracker.ui.MainWindow;
import com.habittracker.util.Constants; 
import com.habittracker.util.Logger; 
import com.habittracker.database.DBConnection;
 
import javax.swing.*; 
 
/** 
 * Main application entry point 
 */ 
public class MainApp { 
     
    /** 
     * Main method - start the application 
     */ 
    public static void main(String[] args) { 
        // Set system look and feel to match OS 
        try { 
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); 
        } catch (Exception e) { 
            Logger.warn("Could not set system look and feel"); 
        } 
         
        // Log application startup 
        Logger.info("========================================"); 
        Logger.info(Constants.APP_NAME + " v" + Constants.APP_VERSION + " Starting"); 
        Logger.info("========================================"); 
        
        // Initialize DB Connection
        try {
            DBConnection.getInstance().getConnection();
        } catch (Exception e) {
            Logger.error("Failed to connect to database at startup", e);
        }
         
        // Launch the main window on EDT (Event Dispatch Thread) 
        SwingUtilities.invokeLater(() -> { 
            try { 
                MainWindow mainWindow = new MainWindow(); 
                mainWindow.setVisible(true); 
                Logger.info("Main window launched successfully"); 
            } catch (Exception e) { 
                Logger.error("Failed to launch main window", e); 
                JOptionPane.showMessageDialog( 
                    null, 
                    "Failed to start application: " + e.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE 
                ); 
                System.exit(1); 
            } 
        }); 
    } 
} 
