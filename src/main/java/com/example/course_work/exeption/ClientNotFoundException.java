package com.example.course_work.exeption;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(Long id) {
        super("Client not found with ID: " + id);
    }
}