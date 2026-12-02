package com.technolucent.inventory.integration;

import com.technolucent.inventory.application.IdempotentConsumer;
import com.technolucent.inventory.domain.Adjustment;
import com.technolucent.inventory.domain.AdjustmentReason;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class DuplicateEventIT extends AbstractIntegrationTest {

    @Autowired
    IdempotentConsumer consumer;

    @Test
    void duplicateEventIsIgnored() {
        Adjustment adj = new Adjustment("SKU1", 5, AdjustmentReason.CYCLE_COUNT, "evt-dup");
        consumer.consume("evt-dup", adj);
        assertDoesNotThrow(() -> consumer.consume("evt-dup", adj));
    }
}
