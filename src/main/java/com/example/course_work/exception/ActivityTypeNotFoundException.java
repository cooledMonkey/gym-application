package com.example.course_work.exception;

public class ActivityTypeNotFoundException extends RuntimeException{
    public ActivityTypeNotFoundException(Long id) {
        super("Вид активности не найден с id: " + id);
    }
}
