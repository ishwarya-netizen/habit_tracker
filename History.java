/* 
 * Purpose: History entity model 
 * Location: src/main/java/com/habittracker/model/History.java 
 */ 
 
package com.habittracker.model; 
 
import java.time.LocalDate; 
import java.time.LocalDateTime; 
import java.time.LocalTime; 
 
/** 
 * History entity representing a habit completion record 
 */ 
public class History { 
     
    private int id; 
    private int habitId; 
    private LocalDate date; 
    private LocalTime time; 
    private String status;              // COMPLETED, SKIPPED, MISSED 
    private String notes; 
    private LocalDateTime completedAt; 
    private LocalDateTime createdAt; 
     
    // Constructors 
    public History() {} 
     
    public History(int habitId, LocalDate date, String status) { 
        this.habitId = habitId; 
        this.date = date; 
        this.status = status; 
    } 
     
    public History(int id, int habitId, LocalDate date, LocalTime time, 
                   String status, String notes, LocalDateTime completedAt, 
                   LocalDateTime createdAt) { 
        this.id = id; 
        this.habitId = habitId; 
        this.date = date; 
        this.time = time; 
        this.status = status; 
        this.notes = notes; 
        this.completedAt = completedAt; 
        this.createdAt = createdAt; 
    } 
     
    // Getters and Setters 
    public int getId() { return id; } 
    public void setId(int id) { this.id = id; } 
     
    public int getHabitId() { return habitId; } 
    public void setHabitId(int habitId) { this.habitId = habitId; } 
     
    public LocalDate getDate() { return date; } 
    public void setDate(LocalDate date) { this.date = date; } 
     
    public LocalTime getTime() { return time; } 
    public void setTime(LocalTime time) { this.time = time; } 
     
    public String getStatus() { return status; } 
    public void setStatus(String status) { this.status = status; } 
     
    public String getNotes() { return notes; } 
    public void setNotes(String notes) { this.notes = notes; } 
     
    public LocalDateTime getCompletedAt() { return completedAt; } 
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; } 
     
    public LocalDateTime getCreatedAt() { return createdAt; } 
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; } 
     
    @Override 
    public String toString() { 
        return "History{" + 
                "id=" + id + 
                ", habitId=" + habitId + 
                ", date=" + date + 
                ", status='" + status + '\'' + 
                '}'; 
    } 
} 
