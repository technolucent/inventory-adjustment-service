package com.technolucent.inventory.application;

import com.technolucent.inventory.domain.Adjustment;
import com.technolucent.inventory.infrastructure.persistence.ProcessedEvent;
import com.technolucent.inventory.infrastructure.persistence.ProcessedEventRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        try {
            processedRepo.save(new ProcessedEvent(eventId));
            adjustmentService.apply(adjustment);
        } catch (DataIntegrityViolationException e) {
            // duplicate — already handled
        }
    }
}
