package com.technolucent.inventory.api;

import com.technolucent.inventory.application.AdjustmentService;
import com.technolucent.inventory.domain.Adjustment;
import com.technolucent.inventory.domain.AdjustmentReason;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/adjustments")
public class AdjustmentController {

    private final AdjustmentService adjustmentService;

    public AdjustmentController(AdjustmentService adjustmentService) {
        this.adjustmentService = adjustmentService;
    }

    @PostMapping
    public void adjust(@RequestBody AdjustmentRequest req) {
        Adjustment adj = new Adjustment(req.sku(), req.delta(), req.reason(), req.eventId());
        adjustmentService.apply(adj);
    }

    public record AdjustmentRequest(String sku, int delta, AdjustmentReason reason, String eventId) {
    }
}
