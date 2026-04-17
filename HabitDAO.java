package com.habittracker.database; 
 
import com.habittracker.model.Habit; 
import com.habittracker.exception.DatabaseException; 
import com.habittracker.util.Logger; 
 
import java.sql.*; 
import java.time.LocalDateTime; 
import java.util.ArrayList; 
import java.util.List; 
 
public class HabitDAO { 
     
    private Connection connection; 
     
    public HabitDAO() throws DatabaseException { 
        try { 
            this.connection = DBConnection.getInstance().getConnection(); 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to get MySQL connection", e); 
        } 
    } 
     
    public int create(Habit habit) throws DatabaseException { 
        String sql = "INSERT INTO habits (name, description, category, frequency, " + 
                "target_time, reminder_enabled, color, is_active, notes) " + 
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)"; 
         
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { 
            pstmt.setString(1, habit.getName()); 
            pstmt.setString(2, habit.getDescription()); 
            pstmt.setString(3, habit.getCategory()); 
            pstmt.setString(4, habit.getFrequency()); 
            pstmt.setString(5, habit.getTargetTime()); 
            pstmt.setBoolean(6, habit.isReminderEnabled()); 
            pstmt.setString(7, habit.getColor()); 
            pstmt.setBoolean(8, habit.isActive()); 
            pstmt.setString(9, habit.getNotes()); 
             
            pstmt.executeUpdate(); 
             
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) { 
                    int habitId = generatedKeys.getInt(1); 
                    Logger.info("Habit created: " + habit.getName() + " (ID: " + habitId + ")"); 
                    return habitId; 
                } else { 
                    throw new DatabaseException("Failed to get generated habit ID"); 
                }
            } 
             
        } catch (SQLException e) { 
            Logger.error("Error creating habit", e); 
            throw new DatabaseException("Failed to create habit: " + e.getMessage(), e); 
        } 
    } 
     
    public Habit findById(int id) throws DatabaseException { 
        String sql = "SELECT * FROM habits WHERE id = ?"; 
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setInt(1, id); 
            ResultSet rs = pstmt.executeQuery(); 
            if (rs.next()) return mapResultSetToHabit(rs); 
            return null; 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to find habit", e); 
        } 
    } 
     
    public List<Habit> findAllActive() throws DatabaseException { 
        String sql = "SELECT * FROM habits WHERE is_active = 1 ORDER BY name ASC"; 
        try (Statement stmt = connection.createStatement()) { 
            ResultSet rs = stmt.executeQuery(sql); 
            List<Habit> habits = new ArrayList<>(); 
            while (rs.next()) habits.add(mapResultSetToHabit(rs)); 
            return habits; 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to retrieve habits", e); 
        } 
    } 
     
    public List<Habit> findAll() throws DatabaseException { 
        String sql = "SELECT * FROM habits ORDER BY name ASC"; 
        try (Statement stmt = connection.createStatement()) { 
            ResultSet rs = stmt.executeQuery(sql); 
            List<Habit> habits = new ArrayList<>(); 
            while (rs.next()) habits.add(mapResultSetToHabit(rs)); 
            return habits; 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to retrieve habits", e); 
        } 
    } 
     
    public boolean update(Habit habit) throws DatabaseException { 
        String sql = "UPDATE habits SET name=?, description=?, category=?, frequency=?, " + 
                "target_time=?, reminder_enabled=?, color=?, is_active=?, notes=? " + 
                "WHERE id=?"; 
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setString(1, habit.getName()); 
            pstmt.setString(2, habit.getDescription()); 
            pstmt.setString(3, habit.getCategory()); 
            pstmt.setString(4, habit.getFrequency()); 
            pstmt.setString(5, habit.getTargetTime()); 
            pstmt.setBoolean(6, habit.isReminderEnabled()); 
            pstmt.setString(7, habit.getColor()); 
            pstmt.setBoolean(8, habit.isActive()); 
            pstmt.setString(9, habit.getNotes()); 
            pstmt.setInt(10, habit.getId()); 
            return pstmt.executeUpdate() > 0; 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to update habit", e); 
        } 
    } 
     
    public boolean delete(int id) throws DatabaseException { 
        String sql = "DELETE FROM habits WHERE id=?"; 
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setInt(1, id); 
            return pstmt.executeUpdate() > 0; 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to delete habit", e); 
        } 
    } 
     
    public int countActive() throws DatabaseException { 
        String sql = "SELECT COUNT(*) FROM habits WHERE is_active = 1"; 
        try (Statement stmt = connection.createStatement()) { 
            ResultSet rs = stmt.executeQuery(sql); 
            if (rs.next()) return rs.getInt(1); 
            return 0; 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to count habits", e); 
        } 
    } 
     
    public boolean existsByName(String name) throws DatabaseException { 
        String sql = "SELECT 1 FROM habits WHERE name = ? LIMIT 1"; 
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) { 
            pstmt.setString(1, name); 
            ResultSet rs = pstmt.executeQuery(); 
            return rs.next(); 
        } catch (SQLException e) { 
            throw new DatabaseException("Failed to check habit existence", e); 
        } 
    } 
     
    private Habit mapResultSetToHabit(ResultSet rs) throws SQLException { 
        return new Habit( 
            rs.getInt("id"), 
            rs.getString("name"), 
            rs.getString("category"), 
            rs.getString("frequency"), 
            rs.getString("target_time"), 
            rs.getBoolean("reminder_enabled"), 
            rs.getString("color"), 
            LocalDateTime.parse(rs.getString("created_at").replace(" ", "T")), 
            LocalDateTime.parse(rs.getString("updated_at").replace(" ", "T")), 
            rs.getBoolean("is_active"), 
            rs.getString("notes") 
        ); 
    } 
}
