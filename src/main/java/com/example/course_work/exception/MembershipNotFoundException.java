package com.example.course_work.exception;

public class MembershipNotFoundException extends RuntimeException{
    public MembershipNotFoundException(Long id) {
        super("Абонемент не найден с id: " + id);
    }
}
