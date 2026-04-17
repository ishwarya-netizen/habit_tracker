/* 
 * Purpose: Custom logging utility for the application 
 * Location: src/main/java/com/habittracker/util/Logger.java 
 */ 
 
package com.habittracker.util; 
 
import java.io.File;
import java.io.FileWriter; 
import java.io.IOException; 
import java.io.PrintWriter; 
import java.time.LocalDateTime; 
import java.time.format.DateTimeFormatter; 
 
public class Logger { 
     
    private static final DateTimeFormatter formatter =  
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); 
    private static PrintWriter fileWriter; 
    private static boolean consoleLogging = true; 
     
    static { 
        try { 
            File logDir = new File("logs");
            if (!logDir.exists()) {
                logDir.mkdirs();
            }
            fileWriter = new PrintWriter(new FileWriter(Constants.LOG_FILE, true)); 
        } catch (IOException e) { 
            System.err.println("Failed to initialize logger: " + e.getMessage()); 
        } 
    } 
     
    /** 
     * Log info level message 
     */ 
    public static void info(String message) { 
        log("INFO", message, null); 
    } 
     
    /** 
     * Log warning level message 
     */ 
    public static void warn(String message) { 
        log("WARN", message, null); 
    } 
     
    /** 
     * Log error level message with exception 
     */ 
    public static void error(String message, Throwable throwable) { 
        log("ERROR", message, throwable); 
    } 
     
    /** 
     * Log debug level message 
     */ 
    public static void debug(String message) { 
        log("DEBUG", message, null); 
    } 
     
    /** 
     * Main logging method 
     */ 
    private static void log(String level, String message, Throwable throwable) { 
        String timestamp = LocalDateTime.now().format(formatter); 
        String logMessage = String.format("[%s] %s - %s", timestamp, level, message); 
         
        // Console output 
        if (consoleLogging) { 
            System.out.println(logMessage); 
        } 
         
        // File output 
        if (fileWriter != null) { 
            fileWriter.println(logMessage); 
            if (throwable != null) { 
                throwable.printStackTrace(fileWriter); 
            } 
            fileWriter.flush(); 
        } 
    } 
     
    /** 
     * Close the logger and flush all output 
     */ 
    public static void close() { 
        if (fileWriter != null) { 
            fileWriter.close(); 
        } 
    } 
} 
