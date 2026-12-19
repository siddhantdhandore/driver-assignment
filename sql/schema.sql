-- PLEASE NOT THIS ARE OPTIONAL QUERIES FOR TESTING.
--
-- One row per request to the assignment API.
CREATE TABLE assignment_batches (
    batch_id            CHAR(36) PRIMARY KEY,
    number_of_drivers   INT NOT NULL,
    number_of_customers INT NOT NULL
);

CREATE TABLE customer_orders (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    batch_id          CHAR(36) NOT NULL,
    customer_number   INT NOT NULL,
    arrival_time      INT NOT NULL,
    delivery_time     INT NOT NULL,
    driver_number     INT NULL,
    assignment_status VARCHAR(20) NULL,
    CONSTRAINT uk_order_batch_customer UNIQUE (batch_id, customer_number),
    CONSTRAINT fk_orders_batch FOREIGN KEY (batch_id)
        REFERENCES assignment_batches (batch_id) ON DELETE CASCADE
);