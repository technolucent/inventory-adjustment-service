package com.technolucent.inventory.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory_ledger")
public class InventoryLedgerEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sku;
    private int delta;
    private String reason;
    private String eventId;

    public InventoryLedgerEntry() {
    }

    public InventoryLedgerEntry(String sku, int delta, String reason, String eventId) {
        this.sku = sku;
        this.delta = delta;
        this.reason = reason;
        this.eventId = eventId;
    }
}
