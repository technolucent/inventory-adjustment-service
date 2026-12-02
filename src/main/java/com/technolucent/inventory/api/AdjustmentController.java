package com.technolucent.inventory.api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.technolucent.inventory.application.IdempotentConsumer;
import com.technolucent.inventory.domain.Adjustment;
import com.technolucent.inventory.domain.AdjustmentReason;

@RestController
@RequestMapping("/adjustments")
public class AdjustmentController {

    private final IdempotentConsumer consumer;

    public AdjustmentController(IdempotentConsumer consumer) {
        this.consumer = consumer;
    }

    @PostMapping
    public void adjust(@RequestBody AdjustmentRequest req) {
        Adjustment adj = new Adjustment(req.sku(), req.delta(), req.reason(), req.eventId());
        consumer.consume(req.eventId(), adj);
    }

    public record AdjustmentRequest(String sku, int delta, AdjustmentReason reason, String eventId) {}
}
