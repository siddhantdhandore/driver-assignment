-- PLEASE NOT THIS ARE OPTIONAL QUERIES FOR TESTING.
--
-- 1. All batches with their driver and order counts
SELECT batch_id, number_of_drivers, number_of_customers
FROM assignment_batches;

-- 2. Result of one batch in the same format as the console output
--    (C1 - D1 ... C6 - No Food :-()
SELECT CONCAT('C', customer_number, ' - ',
              CASE WHEN driver_number IS NULL
                   THEN 'No Food :-('
                   ELSE CONCAT('D', driver_number)
              END) AS result
FROM customer_orders
WHERE batch_id = '82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0'
ORDER BY customer_number;

-- 3. Full order details of one batch
SELECT customer_number, arrival_time, delivery_time, driver_number, assignment_status
FROM customer_orders
WHERE batch_id = '82d8fd92-b7ff-4faf-bb5b-5e4f9dc505c0'
ORDER BY customer_number;
