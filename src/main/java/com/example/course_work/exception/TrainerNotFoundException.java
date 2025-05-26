package com.example.course_work.exception;

public class TrainerNotFoundException extends RuntimeException{
    public TrainerNotFoundException(Long id){
        super("Тренер не найден с id: " + id);
    }
}
