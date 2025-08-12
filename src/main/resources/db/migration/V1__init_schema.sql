CREATE TABLE transactions (
  id VARCHAR(36) PRIMARY KEY,
  merchant_id VARCHAR(100) NOT NULL,
  amount_cents BIGINT NOT NULL,
  currency VARCHAR(10) NOT NULL,
  channel VARCHAR(20) NOT NULL,
  status VARCHAR(20) NOT NULL,
  idempotency_key VARCHAR(255),
  created_at TIMESTAMP DEFAULT now(),
  updated_at TIMESTAMP DEFAULT now(),
  UNIQUE (merchant_id, idempotency_key)
);

CREATE TABLE outbox (
  id VARCHAR(36) PRIMARY KEY,
  aggregate_id VARCHAR(36),
  type VARCHAR(100),
  payload TEXT,
  published BOOLEAN DEFAULT false,
  created_at TIMESTAMP DEFAULT now()
);
