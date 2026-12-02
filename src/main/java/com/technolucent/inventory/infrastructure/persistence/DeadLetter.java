package com.technolucent.inventory.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
public class DeadLetter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String eventId;
    private String reason;
    private String payload;

    public DeadLetter() {
    }

    public DeadLetter(String eventId, String reason, String payload) {
        this.eventId = eventId;
        this.reason = reason;
        this.payload = payload;
    }
}
