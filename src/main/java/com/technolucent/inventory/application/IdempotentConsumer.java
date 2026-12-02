package com.technolucent.inventory.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.technolucent.inventory.domain.Adjustment;
import com.technolucent.inventory.infrastructure.persistence.ProcessedEvent;
import com.technolucent.inventory.infrastructure.persistence.ProcessedEventRepository;

@Service
public class IdempotentConsumer {

    private final ProcessedEventRepository processedRepo;
    private final AdjustmentService adjustmentService;

    public IdempotentConsumer(ProcessedEventRepository processedRepo, AdjustmentService adjustmentService) {
        this.processedRepo = processedRepo;
        this.adjustmentService = adjustmentService;
    }

    @Transactional
    public void consume(String eventId, Adjustment adjustment) {
        if (processedRepo.existsById(eventId)) {
            return; // already handled
        }
        processedRepo.save(new ProcessedEvent(eventId));
        adjustmentService.apply(adjustment);
    }
}
