package com.technolucent.inventory.application;

import com.technolucent.inventory.infrastructure.persistence.OutboxEvent;
import com.technolucent.inventory.infrastructure.persistence.OutboxRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class OutboxPoller {

    private final OutboxRepository outboxRepo;

    public OutboxPoller(OutboxRepository outboxRepo) {
        this.outboxRepo = outboxRepo;
    }

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void poll() {
        List<OutboxEvent> events = outboxRepo.findByPublishedFalse();
        for (OutboxEvent event : events) {
            // publish logic here (log for now)
            event.setPublished(true); // need setter or update method
        }
    }
}
