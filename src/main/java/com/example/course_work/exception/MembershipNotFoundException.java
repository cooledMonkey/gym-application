package com.example.course_work.exception;

public class MembershipNotFoundException extends RuntimeException{
    public MembershipNotFoundException(Long id) {
        super("Membership not found with ID: " + id);
    }
}
