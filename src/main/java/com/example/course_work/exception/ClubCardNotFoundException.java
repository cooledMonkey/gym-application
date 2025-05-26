package com.example.course_work.exception;

public class ClubCardNotFoundException extends RuntimeException {
    public ClubCardNotFoundException(Long id) {
        super("Клубная карта не найдена с id: " + id);
    }
}
