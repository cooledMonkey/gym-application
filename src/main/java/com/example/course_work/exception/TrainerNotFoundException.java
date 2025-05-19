package com.example.course_work.exception;

public class TrainerNotFoundException extends RuntimeException{
    public TrainerNotFoundException(Long id){
        super("Trainer not found with ID: " + id);
    }
}
