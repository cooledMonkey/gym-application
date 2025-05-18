package com.example.course_work.exeption;

public class ObjectRemovalDenied extends RuntimeException {
    public ObjectRemovalDenied() {
        super("Сannot be deleted because this object has dependent objects");
    }
}
