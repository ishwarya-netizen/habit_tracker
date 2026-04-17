/* 
 * Purpose: Data Access Object for History entity 
 * Location: src/main/java/com/habittracker/database/HistoryDAO.java 
 */ 
 
package com.habittracker.database; 
 
import com.habittracker.model.History; 
import com.habittracker.exception.DatabaseException; 
import com.habittracker.util.Logger; 
 
import java.sql.*; 
import java.time.LocalDate; 
import java.time.LocalTime; 
import java.util.ArrayList; 
import java.util.List; 
 
/** 
 * Data Access Object for History entity 
 */ 
public class HistoryDAO { 
     
    private Connection connection; 
     
    public HistoryDAO() throws DatabaseException { 
        try { 
            this.connection = DBConnection.getInstance().getConnection(); 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to get database connection", e); 
        } 
    } 
     
    /** 
     * Create a new history entry 
     */ 
    public int create(History history) throws DatabaseException { 
        String sql = "INSERT INTO history (habit_id, date, time, status, notes, completed_at) " + 
                "VALUES (?, ?, ?, ?, ?, ?)"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { 
            pstmt.setInt(1, history.getHabitId()); 
            pstmt.setString(2, history.getDate().toString()); 
            pstmt.setString(3, history.getTime() != null ? history.getTime().toString() : null); 
            pstmt.setString(4, history.getStatus()); 
            pstmt.setString(5, history.getNotes()); 
            pstmt.setString(6, java.time.LocalDateTime.now().toString()); 
             
            pstmt.executeUpdate(); 
             
            ResultSet generatedKeys = pstmt.getGeneratedKeys(); 
            if (generatedKeys.next()) { 
                int historyId = generatedKeys.getInt(1); 
                Logger.info("History entry created for habit ID: " + history.getHabitId()); 
                return historyId; 
            } else { 
                throw new DatabaseException("Failed to get generated history ID"); 
            } 
             
        } catch (SQLException e) { 
            Logger.error("Error creating history entry", e); 
            throw new DatabaseException("Failed to create history entry", e); 
        } 
    } 
     
    /** 
     * Find all history entries for a specific habit 
     */ 
    public List<History> findByHabitId(int habitId) throws DatabaseException { 
        String sql = "SELECT * FROM history WHERE habit_id = ? ORDER BY date DESC"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setInt(1, habitId); 
            ResultSet rs = pstmt.executeQuery(); 
            List<History> histories = new ArrayList<>(); 
             
            while (rs.next()) { 
                histories.add(mapResultSetToHistory(rs)); 
            } 
             
            return histories; 
             
        } catch (SQLException e) { 
            Logger.error("Error retrieving history for habit", e); 
            throw new DatabaseException("Failed to retrieve history", e); 
        } 
    } 
     
    /** 
     * Find history entries by date 
     */ 
    public List<History> findByDate(LocalDate date) throws DatabaseException { 
        String sql = "SELECT * FROM history WHERE date = ? ORDER BY time DESC"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setString(1, date.toString()); 
            ResultSet rs = pstmt.executeQuery(); 
            List<History> histories = new ArrayList<>(); 
             
            while (rs.next()) { 
                histories.add(mapResultSetToHistory(rs)); 
            } 
             
            return histories; 
             
        } catch (SQLException e) { 
            Logger.error("Error retrieving history by date", e); 
            throw new DatabaseException("Failed to retrieve history", e); 
        } 
    } 
     
    /** 
     * Find history entries in a date range 
     */ 
    public List<History> findByDateRange(LocalDate startDate, LocalDate endDate) throws DatabaseException { 
        String sql = "SELECT * FROM history WHERE date BETWEEN ? AND ? ORDER BY date DESC"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setString(1, startDate.toString()); 
            pstmt.setString(2, endDate.toString()); 
            ResultSet rs = pstmt.executeQuery(); 
            List<History> histories = new ArrayList<>(); 
             
            while (rs.next()) { 
                histories.add(mapResultSetToHistory(rs)); 
            } 
             
            return histories; 
             
        } catch (SQLException e) { 
            Logger.error("Error retrieving history by date range", e); 
            throw new DatabaseException("Failed to retrieve history", e); 
        } 
    } 
     
    /** 
     * Update a history entry 
     */ 
    public boolean update(History history) throws DatabaseException { 
        String sql = "UPDATE history SET status=?, notes=? WHERE id=?"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setString(1, history.getStatus()); 
            pstmt.setString(2, history.getNotes()); 
            pstmt.setInt(3, history.getId()); 
             
            int affectedRows = pstmt.executeUpdate(); 
            Logger.info("History entry updated: ID " + history.getId()); 
            return affectedRows > 0; 
             
        } catch (SQLException e) { 
            Logger.error("Error updating history entry", e); 
            throw new DatabaseException("Failed to update history entry", e); 
        } 
    } 
     
    /** 
     * Delete a history entry 
     */ 
    public boolean delete(int id) throws DatabaseException { 
        String sql = "DELETE FROM history WHERE id=?"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setInt(1, id); 
            int affectedRows = pstmt.executeUpdate(); 
            Logger.info("History entry deleted: ID " + id); 
            return affectedRows > 0; 
             
        } catch (SQLException e) { 
            Logger.error("Error deleting history entry", e); 
            throw new DatabaseException("Failed to delete history entry", e); 
        } 
    } 
     
    /** 
     * Get latest status for a habit 
     */ 
    public String getLatestStatus(int habitId) throws DatabaseException { 
        String sql = "SELECT status FROM history WHERE habit_id = ? ORDER BY date DESC LIMIT 1"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setInt(1, habitId); 
            ResultSet rs = pstmt.executeQuery(); 
             
            if (rs.next()) { 
                return rs.getString("status"); 
            } 
            return null; 
             
        } catch (SQLException e) { 
            Logger.error("Error getting latest status", e); 
            throw new DatabaseException("Failed to get latest status", e); 
        } 
    } 
     
    /** 
     * Get completion count for a habit in a date range 
     */ 
    public int getCompletedCountInRange(int habitId, LocalDate startDate, LocalDate endDate) throws DatabaseException { 
        String sql = "SELECT COUNT(*) FROM history WHERE habit_id = ? AND status = 'COMPLETED' " + 
                "AND date BETWEEN ? AND ?"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setInt(1, habitId); 
            pstmt.setString(2, startDate.toString()); 
            pstmt.setString(3, endDate.toString()); 
            ResultSet rs = pstmt.executeQuery(); 
             
            if (rs.next()) { 
                return rs.getInt(1); 
            } 
            return 0; 
             
        } catch (SQLException e) { 
            Logger.error("Error counting completed history entries", e); 
            throw new DatabaseException("Failed to count completed entries", e); 
        } 
    } 
     
    /** 
     * Map ResultSet row to History object 
     */ 
    private History mapResultSetToHistory(ResultSet rs) throws SQLException { 
        LocalTime time = null; 
        String timeStr = rs.getString("time"); 
        if (timeStr != null) { 
            time = LocalTime.parse(timeStr); 
        } 
         
        return new History( 
            rs.getInt("id"), 
            rs.getInt("habit_id"), 
            LocalDate.parse(rs.getString("date")), 
            time, 
            rs.getString("status"), 
            rs.getString("notes"), 
            java.time.LocalDateTime.parse(rs.getString("completed_at") != null ? rs.getString("completed_at").replace(" ", "T") : java.time.LocalDateTime.now().toString()), 
            java.time.LocalDateTime.parse(rs.getString("created_at").replace(" ", "T")) 
        ); 
    } 
}
