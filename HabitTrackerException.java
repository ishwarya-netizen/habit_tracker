/* 
 * Purpose: Base custom exception for the application 
 * Location: src/main/java/com/habittracker/exception/HabitTrackerException.java 
 */ 
 
package com.habittracker.exception; 
 
/** 
 * Base exception class for Habit Tracker application 
 */ 
public class HabitTrackerException extends Exception { 
     
    public HabitTrackerException(String message) { 
        super(message); 
    } 
     
    public HabitTrackerException(String message, Throwable cause) { 
        super(message, cause); 
    } 
}
