package com.technolucent.inventory.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
public class OutboxEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String eventId;
    private String type;
    private String payload;
    private boolean published = false;

    public OutboxEvent() {
    }

    public OutboxEvent(String eventId, String type, String payload) {
        this.eventId = eventId;
        this.type = type;
        this.payload = payload;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public boolean isPublished() {
        return published;
    }
}
