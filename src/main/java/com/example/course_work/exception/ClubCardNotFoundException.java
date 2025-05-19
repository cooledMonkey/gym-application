package com.example.course_work.exception;

public class ClubCardNotFoundException extends RuntimeException {
    public ClubCardNotFoundException(Long id) {
        super("Club card not found with ID: " + id);
    }
}
