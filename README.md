# Inventory Adjustment Service

Event-driven inventory adjustments with PostgreSQL outbox, idempotency, and optimistic locking.

## Problem

Process cycle-count adjustments reliably without duplicates or lost updates under concurrent access.

## Solution

- Single transactional write: stock update + ledger + outbox
- Idempotent consumer (dedupe by event ID)
- Optimistic locking (`@Version`) on stock row
- Dead-letter queue for invalid adjustments
- Outbox poller for reliable event publishing

## Failure Handling

| Scenario | Behavior |
|----------|----------|
| Duplicate event | Ack and drop |
| Invalid adjustment (delta = 0) | Dead-letter immediately |
| Transient DB / lock error | Retry with backoff, then DLQ |
| Concurrent update on same SKU | OptimisticLockException → retry |
| Adjustment before initial count | Reject to DLQ |

## Idempotency

Duplicate events with the same `eventId` are ignored. The consumer checks `processed_events` before applying any adjustment. A second request with an already-seen event ID returns success without changing stock or writing a new ledger row.

## Quick Start

```bash
docker compose up -d
mvn spring-boot:run

## API
curl -X POST http://localhost:8080/adjustments \
  -H "Content-Type: application/json" \
  -d '{"sku":"SKU1","delta":10,"reason":"CYCLE_COUNT","eventId":"evt-1"}'

