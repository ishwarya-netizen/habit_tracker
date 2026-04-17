/* 
 * Purpose: Exception for input validation errors 
 * Location: src/main/java/com/habittracker/exception/ValidationException.java 
 */ 
 
package com.habittracker.exception; 
 
/** 
 * Exception thrown when user input validation fails 
 */ 
public class ValidationException extends HabitTrackerException { 
     
    public ValidationException(String message) { 
        super(message); 
    } 
     
    public ValidationException(String message, Throwable cause) { 
        super(message, cause); 
    } 
}
