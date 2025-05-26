package com.example.course_work.exception;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(Long id) {
        super("Клиент не найден с id: " + id);
    }
}