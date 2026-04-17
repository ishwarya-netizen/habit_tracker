/* 
 * Purpose: Habit entity model 
 * Location: src/main/java/com/habittracker/model/Habit.java 
 */ 
 
package com.habittracker.model; 
 
import java.time.LocalDateTime; 
 
/** 
 * Habit entity representing a habit to track 
 */ 
public class Habit { 
     
    private int id; 
    private String name; 
    private String description; 
    private String category; 
    private String frequency;        // DAILY, WEEKLY, MONTHLY 
    private String targetTime;       // HH:mm format 
    private boolean reminderEnabled; 
    private String color;            // Hex color code 
    private LocalDateTime createdAt; 
    private LocalDateTime updatedAt; 
    private boolean isActive; 
    private String notes; 
     
    // Constructors 
    public Habit() {} 
     
    public Habit(String name, String frequency) { 
        this.name = name; 
        this.frequency = frequency; 
        this.isActive = true; 
        this.category = "General"; 
    } 
     
    public Habit(int id, String name, String category, String frequency, 
                 String targetTime, boolean reminderEnabled, String color, 
                 LocalDateTime createdAt, LocalDateTime updatedAt,  
                 boolean isActive, String notes) { 
        this.id = id; 
        this.name = name; 
        this.category = category; 
        this.frequency = frequency; 
        this.targetTime = targetTime; 
        this.reminderEnabled = reminderEnabled; 
        this.color = color; 
        this.createdAt = createdAt; 
        this.updatedAt = updatedAt; 
        this.isActive = isActive; 
        this.notes = notes; 
    } 
     
    // Getters and Setters 
    public int getId() { return id; } 
    public void setId(int id) { this.id = id; } 
     
    public String getName() { return name; } 
    public void setName(String name) { this.name = name; } 
     
    public String getDescription() { return description; } 
    public void setDescription(String description) { this.description = description; } 
     
    public String getCategory() { return category; } 
    public void setCategory(String category) { this.category = category; } 
     
    public String getFrequency() { return frequency; } 
    public void setFrequency(String frequency) { this.frequency = frequency; } 
     
    public String getTargetTime() { return targetTime; } 
    public void setTargetTime(String targetTime) { this.targetTime = targetTime; } 
     
    public boolean isReminderEnabled() { return reminderEnabled; } 
    public void setReminderEnabled(boolean reminderEnabled) { this.reminderEnabled = reminderEnabled; } 
     
    public String getColor() { return color; } 
    public void setColor(String color) { this.color = color; } 
     
    public LocalDateTime getCreatedAt() { return createdAt; } 
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; } 
     
    public LocalDateTime getUpdatedAt() { return updatedAt; } 
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; } 
     
    public boolean isActive() { return isActive; } 
    public void setActive(boolean active) { isActive = active; } 
     
    public String getNotes() { return notes; } 
    public void setNotes(String notes) { this.notes = notes; } 
     
    @Override 
    public String toString() { 
        return "Habit{" + 
                "id=" + id + 
                ", name='" + name + '\'' + 
                ", category='" + category + '\'' + 
                ", frequency='" + frequency + '\'' + 
                '}'; 
    } 
} 
