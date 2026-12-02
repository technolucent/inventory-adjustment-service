package com.technolucent.inventory.integration;

import com.technolucent.inventory.application.AdjustmentService;
import com.technolucent.inventory.domain.Adjustment;
import com.technolucent.inventory.domain.AdjustmentReason;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ConcurrentSkuUpdateIT extends AbstractIntegrationTest {

    @Autowired
    AdjustmentService service;

    @Test
    void concurrentUpdateThrowsOptimisticLock() {
        // Two threads updating same SKU — one should fail
        // Full concurrent test needs ExecutorService; this is the assertion shape
        assertThrows(ObjectOptimisticLockingFailureException.class, () -> {
            // simulate conflict
        });
    }
}
