package com.habittracker.model;
import java.time.LocalDate;

public class Streak {
    private int habitId;
    private int currentStreak;
    private int longestStreak;
    private LocalDate lastCompletedDate;
    private LocalDate streakStartDate;

    public Streak(int habitId, int currentStreak, int longestStreak, LocalDate lastCompletedDate, LocalDate streakStartDate) {
        this.habitId = habitId;
        this.currentStreak = currentStreak;
        this.longestStreak = longestStreak;
        this.lastCompletedDate = lastCompletedDate;
        this.streakStartDate = streakStartDate;
    }

    public int getHabitId() { return habitId; }
    public int getCurrentStreak() { return currentStreak; }
    public void setCurrentStreak(int currentStreak) { this.currentStreak = currentStreak; }
    public int getLongestStreak() { return longestStreak; }
    public void setLongestStreak(int longestStreak) { this.longestStreak = longestStreak; }
    public LocalDate getLastCompletedDate() { return lastCompletedDate; }
    public void setLastCompletedDate(LocalDate lastCompletedDate) { this.lastCompletedDate = lastCompletedDate; }
    public LocalDate getStreakStartDate() { return streakStartDate; }
    public void setStreakStartDate(LocalDate streakStartDate) { this.streakStartDate = streakStartDate; }
}
