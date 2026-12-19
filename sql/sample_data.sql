-- PLEASE NOT THIS ARE OPTIONAL QUERIES FOR TESTING.
--
-- =====================================================================
-- Sample data: the example from the problem statement (6 orders, 2 drivers)
-- Run after schema.sql.
-- =====================================================================

INSERT INTO assignment_batches (batch_id, number_of_drivers, number_of_customers)
VALUES ('82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0', 2, 6);

INSERT INTO customer_orders
    (batch_id, customer_number, arrival_time, delivery_time, driver_number, assignment_status)
VALUES
    ('82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0', 1,  1, 10, 1,    'ASSIGNED'),
    ('82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0', 2,  4, 20, 2,    'ASSIGNED'),
    ('82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0', 3, 15,  5, 1,    'ASSIGNED'),
    ('82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0', 4, 22, 20, 1,    'ASSIGNED'),
    ('82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0', 5, 24, 10, 2,    'ASSIGNED'),
    ('82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0', 6, 25, 10, NULL, 'NO_DRIVER_AVAILABLE');
