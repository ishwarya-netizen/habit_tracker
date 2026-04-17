package com.habittracker.database;

import com.habittracker.model.Streak;
import com.habittracker.exception.DatabaseException;
import com.habittracker.util.Logger;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class StreakDAO {
    private Connection connection;

    public StreakDAO() throws DatabaseException {
        try {
            this.connection = DBConnection.getInstance().getConnection();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get database connection", e);
        }
    }

    public Streak getStreak(int habitId) throws DatabaseException {
        String sql = "SELECT * FROM streaks WHERE habit_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, habitId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                LocalDate lastCompleted = rs.getString("last_completed_date") != null 
                    ? LocalDate.parse(rs.getString("last_completed_date")) : null;
                LocalDate startDate = rs.getString("streak_start_date") != null 
                    ? LocalDate.parse(rs.getString("streak_start_date")) : null;
                return new Streak(habitId, rs.getInt("current_streak"), rs.getInt("longest_streak"), lastCompleted, startDate);
            }
            return new Streak(habitId, 0, 0, null, null);
        } catch (SQLException e) {
            Logger.error("Failed to fetch streak for habit: " + habitId, e);
            throw new DatabaseException("Error retrieving streak", e);
        }
    }

    public void recordCompletion(int habitId, LocalDate dateCompleted) throws DatabaseException {
        Streak current = getStreak(habitId);
        int newStreak = current.getCurrentStreak();
        int longest = current.getLongestStreak();
        LocalDate startDate = current.getStreakStartDate();
        
        if (current.getLastCompletedDate() == null) {
            newStreak = 1;
            longest = 1;
            startDate = dateCompleted;
        } else {
            long daysBetween = ChronoUnit.DAYS.between(current.getLastCompletedDate(), dateCompleted);
            if (daysBetween == 1) {
                newStreak += 1;
                if (newStreak > longest) longest = newStreak;
            } else if (daysBetween > 1) {
                newStreak = 1;
                startDate = dateCompleted;
            } else if (daysBetween == 0) {
                return;
            } else if (daysBetween < 0) {
                return;
            }
        }
        
        String sql = "INSERT INTO streaks (habit_id, current_streak, longest_streak, last_completed_date, streak_start_date) " +
                     "VALUES (?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE " +
                     "current_streak = VALUES(current_streak), longest_streak = VALUES(longest_streak), " +
                     "last_completed_date = VALUES(last_completed_date), streak_start_date = VALUES(streak_start_date), updated_at = CURRENT_TIMESTAMP";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, habitId);
            pstmt.setInt(2, newStreak);
            pstmt.setInt(3, longest);
            pstmt.setString(4, dateCompleted.toString());
            pstmt.setString(5, startDate.toString());
            pstmt.executeUpdate();
            Logger.info("Streak recorded for habit " + habitId + ". Current: " + newStreak);
        } catch (SQLException e) {
            Logger.error("Failed to upsert streak", e);
            throw new DatabaseException("Error updating streak", e);
        }
    }
}
