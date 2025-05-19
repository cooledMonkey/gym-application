package com.example.course_work.exception;

public class ObjectRemovalDenied extends RuntimeException {
    public ObjectRemovalDenied() {
        super("Сannot be deleted because this object has dependent objects");
    }
}
