package com.example.course_work.exception;

public class ActivityTypeNotFoundException extends RuntimeException{
    public ActivityTypeNotFoundException(Long id) {
        super("Activity type not found with ID: " + id);
    }
}
