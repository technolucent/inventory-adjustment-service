CREATE TABLE dead_letter (
    id BIGSERIAL PRIMARY KEY,
    event_id VARCHAR(255),
    reason TEXT,
    payload TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);