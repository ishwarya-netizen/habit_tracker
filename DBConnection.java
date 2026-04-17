package com.habittracker.database; 
 

import com.habittracker.util.Logger; 
 
import java.sql.Connection; 
import java.sql.DriverManager; 
import java.sql.SQLException; 
import java.sql.Statement; 
 
public class DBConnection { 
     
    private static DBConnection instance; 
    private Connection connection; 
     
    private DBConnection() { 
        initializeDatabase(); 
    } 
     
    public static synchronized DBConnection getInstance() { 
        if (instance == null) { 
            instance = new DBConnection(); 
        } 
        return instance; 
    } 
     
    private void initializeDatabase() { 
        try { 
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver"); 
             
            // Create connection to MySQL (Requires MySQL Server running on localhost:3306)
            // It will auto-create the habit_tracker database if it does not physically exist.
            String dbUrl = "jdbc:mysql://localhost:3306/habit_tracker?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true"; 
            Logger.info("Attempting connection to MySQL Database: " + dbUrl);
            connection = DriverManager.getConnection(dbUrl, "root", "ishu2007@"); 
             
            Logger.info("MySQL Database connected successfully."); 
            
            // Initialize schema 
            initializeSchema(); 
             
        } catch (ClassNotFoundException e) { 
            Logger.error("MySQL JDBC driver not found", e); 
            throw new RuntimeException("MySQL driver not available", e); 
        } catch (SQLException e) { 
            Logger.error("Database connection failed. Is MySQL Server running on Port 3306?", e); 
            throw new RuntimeException("MySQL connection error", e); 
        } 
    } 
     
    private void initializeSchema() { 
        try (Statement stmt = connection.createStatement()) { 
             
            String habitsTable = "CREATE TABLE IF NOT EXISTS habits (" + 
                    "id INTEGER PRIMARY KEY AUTO_INCREMENT," + 
                    "name VARCHAR(100) NOT NULL UNIQUE," + 
                    "description TEXT," + 
                    "category VARCHAR(50) DEFAULT 'General'," + 
                    "frequency VARCHAR(20) DEFAULT 'DAILY'," + 
                    "target_time VARCHAR(20)," + 
                    "reminder_enabled BOOLEAN DEFAULT 1," + 
                    "color VARCHAR(10) DEFAULT '#3498db'," + 
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP," + 
                    "updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP," + 
                    "is_active BOOLEAN DEFAULT 1," + 
                    "notes TEXT" + 
                    ")"; 
            stmt.execute(habitsTable); 
             
            String historyTable = "CREATE TABLE IF NOT EXISTS history (" + 
                    "id INTEGER PRIMARY KEY AUTO_INCREMENT," + 
                    "habit_id INTEGER NOT NULL," + 
                    "date DATE NOT NULL," + 
                    "time TIME," + 
                    "status VARCHAR(20) DEFAULT 'COMPLETED'," + 
                    "notes TEXT," + 
                    "completed_at DATETIME," + 
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP," + 
                    "FOREIGN KEY (habit_id) REFERENCES habits(id) ON DELETE CASCADE," + 
                    "UNIQUE(habit_id, date)" + 
                    ")"; 
            stmt.execute(historyTable); 
             
            String streaksTable = "CREATE TABLE IF NOT EXISTS streaks (" + 
                    "id INTEGER PRIMARY KEY AUTO_INCREMENT," + 
                    "habit_id INTEGER NOT NULL UNIQUE," + 
                    "current_streak INTEGER DEFAULT 0," + 
                    "longest_streak INTEGER DEFAULT 0," + 
                    "last_completed_date DATE," + 
                    "streak_start_date DATE," + 
                    "updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP," + 
                    "FOREIGN KEY (habit_id) REFERENCES habits(id) ON DELETE CASCADE" + 
                    ")"; 
            stmt.execute(streaksTable); 
             
            String settingsTable = "CREATE TABLE IF NOT EXISTS settings (" +
                    "id INTEGER PRIMARY KEY AUTO_INCREMENT," +
                    "setting_key VARCHAR(100) NOT NULL UNIQUE," +
                    "setting_value TEXT," +
                    "data_type VARCHAR(20) DEFAULT 'STRING'," +
                    "updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP" +
                    ")";
            stmt.execute(settingsTable);

            Logger.info("MySQL database schema mapped successfully"); 
             
        } catch (SQLException e) { 
            Logger.error("Failed to initialize MySQL schema", e); 
            throw new RuntimeException("Schema initialization failed", e); 
        } 
    } 
     
    public Connection getConnection() throws SQLException { 
        if (connection == null || connection.isClosed()) { 
            throw new SQLException("Database connection is closed"); 
        } 
        return connection; 
    } 
     
    public void closeConnection() { 
        if (connection != null) { 
            try { 
                connection.close(); 
                Logger.info("Database connection closed"); 
            } catch (SQLException e) { 
                Logger.error("Error closing database connection", e); 
            } 
        } 
    } 
} 
