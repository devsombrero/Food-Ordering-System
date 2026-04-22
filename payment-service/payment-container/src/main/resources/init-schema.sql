DROP SCHEMA IF EXISTS payment CASCADE^^^
CREATE SCHEMA payment^^^
CREATE EXTENSION IF NOT EXISTS "uuid-ossp"^^^

-- =========================
-- PAYMENTS
-- =========================
DROP TABLE IF EXISTS "payment".payments CASCADE^^^
CREATE TABLE "payment".payments
(
    id uuid NOT NULL,
    customer_id uuid NOT NULL,
    order_id uuid NOT NULL,
    price numeric(10,2) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT payments_pkey PRIMARY KEY (id)
)^^^

-- =========================
-- CREDIT ENTRY
-- =========================
DROP TABLE IF EXISTS "payment".credit_entry CASCADE^^^
CREATE TABLE "payment".credit_entry
(
    id uuid NOT NULL,
    customer_id uuid NOT NULL,
    total_credit_amount numeric(10,2) NOT NULL,
    CONSTRAINT credit_entry_pkey PRIMARY KEY (id)
)^^^

-- =========================
-- CREDIT HISTORY
-- =========================
DROP TABLE IF EXISTS "payment".credit_history CASCADE^^^
CREATE TABLE "payment".credit_history
(
    id uuid NOT NULL,
    customer_id uuid NOT NULL,
    amount numeric(10,2) NOT NULL,
    type VARCHAR(10) NOT NULL,
    CONSTRAINT credit_history_pkey PRIMARY KEY (id)
)^^^

-- =========================
-- ORDER OUTBOX
-- =========================
DROP TABLE IF EXISTS "payment".order_outbox CASCADE^^^

CREATE TABLE "payment".order_outbox
(
    id uuid NOT NULL,
    saga_id uuid NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    processed_at TIMESTAMP WITH TIME ZONE,
    type character varying COLLATE pg_catalog."default" NOT NULL,
    payload jsonb NOT NULL,
    outbox_status character varying(50) NOT NULL,
    payment_status character varying(50) NOT NULL,
    version integer NOT NULL,
    CONSTRAINT order_outbox_pkey PRIMARY KEY (id)
)^^^

CREATE INDEX "payment_order_outbox_saga_status"
    ON "payment".order_outbox
        (type, payment_status)^^^

CREATE UNIQUE INDEX "payment_order_outbox_saga_id_payment_status_outbox_status"
    ON "payment".order_outbox
        (type, saga_id, payment_status, outbox_status)^^^