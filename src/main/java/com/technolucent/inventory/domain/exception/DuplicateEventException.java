package com.technolucent.inventory.domain.exception;

public class DuplicateEventException extends RuntimeException {

    public DuplicateEventException(String eventId) {
        super("Duplicate event: " + eventId);
    }
}
