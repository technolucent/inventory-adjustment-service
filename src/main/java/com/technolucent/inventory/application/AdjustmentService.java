package com.technolucent.inventory.application;

import com.technolucent.inventory.domain.Adjustment;
import com.technolucent.inventory.domain.exception.InvalidAdjustmentException;
import com.technolucent.inventory.infrastructure.persistence.OutboxEvent;
import com.technolucent.inventory.infrastructure.persistence.OutboxRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdjustmentService {

    private final OutboxRepository outboxRepo;

    public AdjustmentService(OutboxRepository outboxRepo) {
        this.outboxRepo = outboxRepo;
    }

    @Transactional
    public void apply(Adjustment adjustment) {
        if (adjustment.delta() == 0) {
            throw new InvalidAdjustmentException("Delta cannot be zero");
        }
        // TODO: stock + ledger writes
        outboxRepo.save(new OutboxEvent(adjustment.eventId(), "AdjustmentApplied", adjustment.toString()));
    }
}
