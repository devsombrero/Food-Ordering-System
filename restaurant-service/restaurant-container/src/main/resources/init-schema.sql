DROP SCHEMA IF EXISTS restaurant CASCADE;

CREATE SCHEMA restaurant;

CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- =========================
-- RESTAURANTS
-- =========================
DROP TABLE IF EXISTS restaurant.restaurants CASCADE;

CREATE TABLE restaurant.restaurants
(
    id uuid NOT NULL,
    name character varying NOT NULL,
    active boolean NOT NULL,
    CONSTRAINT restaurants_pkey PRIMARY KEY (id)
);

-- =========================
-- ORDER APPROVAL
-- =========================
DROP TABLE IF EXISTS restaurant.order_approval CASCADE;

CREATE TABLE restaurant.order_approval
(
    id uuid NOT NULL,
    restaurant_id uuid NOT NULL,
    order_id uuid NOT NULL,
    status character varying(50) NOT NULL,
    CONSTRAINT order_approval_pkey PRIMARY KEY (id)
);

-- =========================
-- PRODUCTS
-- =========================
DROP TABLE IF EXISTS restaurant.products CASCADE;

CREATE TABLE restaurant.products
(
    id uuid NOT NULL,
    name character varying NOT NULL,
    price numeric(10,2) NOT NULL,
    available boolean NOT NULL,
    CONSTRAINT products_pkey PRIMARY KEY (id)
);

-- =========================
-- RESTAURANT PRODUCTS
-- =========================
DROP TABLE IF EXISTS restaurant.restaurant_products CASCADE;

CREATE TABLE restaurant.restaurant_products
(
    id uuid NOT NULL,
    restaurant_id uuid NOT NULL,
    product_id uuid NOT NULL,
    CONSTRAINT restaurant_products_pkey PRIMARY KEY (id)
);

ALTER TABLE restaurant.restaurant_products
    ADD CONSTRAINT FK_RESTAURANT_ID FOREIGN KEY (restaurant_id)
        REFERENCES restaurant.restaurants (id)
        ON DELETE RESTRICT;

ALTER TABLE restaurant.restaurant_products
    ADD CONSTRAINT FK_PRODUCT_ID FOREIGN KEY (product_id)
        REFERENCES restaurant.products (id)
        ON DELETE RESTRICT;

-- =========================
-- ORDER OUTBOX (RESTAURANT)
-- =========================
DROP TABLE IF EXISTS restaurant.order_outbox CASCADE;

CREATE TABLE restaurant.order_outbox
(
    id uuid NOT NULL,
    saga_id uuid NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    processed_at TIMESTAMP WITH TIME ZONE,
    type character varying COLLATE pg_catalog."default" NOT NULL,
    payload jsonb NOT NULL,
    outbox_status character varying(50) NOT NULL,
    approval_status character varying(50) NOT NULL,
    version integer NOT NULL,
    CONSTRAINT order_outbox_pkey PRIMARY KEY (id)
);

CREATE INDEX "restaurant_order_outbox_saga_status"
    ON restaurant.order_outbox
        (type, approval_status);

CREATE UNIQUE INDEX "restaurant_order_outbox_saga_id"
    ON restaurant.order_outbox
        (type, saga_id, approval_status, outbox_status);

-- =========================
-- MATERIALIZED VIEW
-- =========================
DROP MATERIALIZED VIEW IF EXISTS restaurant.order_restaurant_m_view;

CREATE MATERIALIZED VIEW restaurant.order_restaurant_m_view AS
SELECT r.id AS restaurant_id,
       r.name AS restaurant_name,
       r.active AS restaurant_active,
       p.id AS product_id,
       p.name AS product_name,
       p.price AS product_price,
       p.available AS product_available
FROM restaurant.restaurants r
         JOIN restaurant.restaurant_products rp ON r.id = rp.restaurant_id
         JOIN restaurant.products p ON p.id = rp.product_id
    WITH DATA;

REFRESH MATERIALIZED VIEW restaurant.order_restaurant_m_view;