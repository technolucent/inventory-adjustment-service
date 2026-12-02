CREATE TABLE sku_quantity (
    sku VARCHAR(100) PRIMARY KEY,
    quantity INT NOT NULL,
    version INT NOT NULL DEFAULT 0
);

CREATE TABLE inventory_ledger (
    id BIGSERIAL PRIMARY KEY,
    sku VARCHAR(100) NOT NULL,
    delta INT NOT NULL,
    reason VARCHAR(50) NOT NULL,
    event_id VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);