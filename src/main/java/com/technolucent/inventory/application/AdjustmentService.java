package com.technolucent.inventory.application;

import com.technolucent.inventory.domain.Adjustment;
import com.technolucent.inventory.domain.exception.InvalidAdjustmentException;
import com.technolucent.inventory.infrastructure.persistence.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdjustmentService {

    private final OutboxRepository outboxRepo;
    private final AdjustmentRepository adjustmentRepo;
    private final LedgerRepository ledgerRepo;

    public AdjustmentService(OutboxRepository outboxRepo,
            AdjustmentRepository adjustmentRepo,
            LedgerRepository ledgerRepo) {
        this.outboxRepo = outboxRepo;
        this.adjustmentRepo = adjustmentRepo;
        this.ledgerRepo = ledgerRepo;
    }

    @Transactional
    public void apply(Adjustment adjustment) {
        if (adjustment.delta() == 0) {
            throw new InvalidAdjustmentException("Delta cannot be zero");
        }

        SkuQuantityEntity stock = adjustmentRepo.findById(adjustment.sku())
                .orElse(new SkuQuantityEntity(adjustment.sku(), 0));
        stock.setQuantity(stock.getQuantity() + adjustment.delta());
        adjustmentRepo.save(stock);

        ledgerRepo.save(new InventoryLedgerEntry(
                adjustment.sku(), adjustment.delta(), adjustment.reason().name(), adjustment.eventId()));
        outboxRepo.save(new OutboxEvent(adjustment.eventId(), "AdjustmentApplied", adjustment.toString()));
    }
}
