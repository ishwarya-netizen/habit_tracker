package com.habittracker.database;

import com.habittracker.exception.DatabaseException;
import com.habittracker.util.Logger;

import java.sql.*;

public class SettingsDAO {
    private Connection connection;

    public SettingsDAO() throws DatabaseException {
        try {
            this.connection = DBConnection.getInstance().getConnection();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get database connection", e);
        }
    }

    public String getSetting(String key, String defaultValue) throws DatabaseException {
        String sql = "SELECT setting_value FROM settings WHERE setting_key = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, key);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("setting_value");
            }
            return defaultValue;
        } catch (SQLException e) {
            Logger.error("Error retrieving setting: " + key, e);
            throw new DatabaseException("Failed to get setting", e);
        }
    }

    public void saveSetting(String key, String value) throws DatabaseException {
        String sql = "INSERT INTO settings (setting_key, setting_value) VALUES (?, ?) " +
                     "ON DUPLICATE KEY UPDATE setting_value = VALUES(setting_value), updated_at = CURRENT_TIMESTAMP";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, key);
            pstmt.setString(2, value);
            pstmt.executeUpdate();
            Logger.info("Setting saved: " + key + "=" + value);
        } catch (SQLException e) {
            Logger.error("Error saving setting: " + key, e);
            throw new DatabaseException("Failed to save setting", e);
        }
    }
}
