# Inventory Adjustment Service

Event-driven inventory adjustments with PostgreSQL outbox, idempotency, and optimistic locking.

## Problem
Process cycle-count adjustments reliably without duplicates or lost updates.

## Solution
- Idempotent consumer (dedupe by event ID)
- Single transaction: processed event + adjustment + ledger + outbox
- Optimistic locking (`@Version`) on stock row
- Dead-letter for invalid adjustments
- Outbox poller for reliable publishing

## Failure Handling

| Scenario | Behavior |
|----------|----------|
| Duplicate event | Ack and drop |
| Invalid adjustment | Dead-letter immediately |
| Transient DB error | Retry then DLQ |
| Concurrent update | OptimisticLockException → retry |
| Out-of-order (no initial count) | Reject to DLQ |

## Quick Start
```bash
docker compose up -d
./mvnw spring-boot:run

## TESTS
DuplicateEventIT
OutOfOrderEventIT
DbFailureMidTransactionIT
ConcurrentSkuUpdateIT
DeadLetterIT