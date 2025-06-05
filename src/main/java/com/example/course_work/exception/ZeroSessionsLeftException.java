package com.example.course_work.exception;

public class ZeroSessionsLeftException extends RuntimeException {
    public ZeroSessionsLeftException() {
        super("У клиента не осталось посещений");
    }
}
