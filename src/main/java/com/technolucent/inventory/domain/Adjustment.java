package com.technolucent.inventory.domain;

public record Adjustment(String sku, int delta, AdjustmentReason reason, String eventId) {}
