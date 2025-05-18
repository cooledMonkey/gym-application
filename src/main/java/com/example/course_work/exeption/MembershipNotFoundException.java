package com.example.course_work.exeption;

public class MembershipNotFoundException extends RuntimeException{
    public MembershipNotFoundException(Long id) {
        super("Membership not found with ID: " + id);
    }
}
