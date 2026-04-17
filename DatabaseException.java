/* 
 * Purpose: Exception for database-related errors 
 * Location: src/main/java/com/habittracker/exception/DatabaseException.java 
 */ 
 
package com.habittracker.exception; 
 
/** 
 * Exception thrown when database operations fail 
 */ 
public class DatabaseException extends HabitTrackerException { 
     
    public DatabaseException(String message) { 
        super(message); 
    } 
     
    public DatabaseException(String message, Throwable cause) { 
        super(message, cause); 
    } 
}
