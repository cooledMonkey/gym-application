package com.example.course_work.exception;

public class ObjectRemovalDenied extends RuntimeException {
    public ObjectRemovalDenied() {
        super("Невозможно удалить, так как у этого объекта есть зависимые объекты");
    }
}
