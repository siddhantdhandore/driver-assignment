package org.example.service;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class OrderAssignmentServiceTest {

    private OrderAssignmentService service;

    @BeforeEach
    void setUp() {
        service = new OrderAssignmentService();
    }

    private OrderInput toOrderInput(int[][] orders) {
        return new OrderInput() {
            @Override
            public int size() {
                return orders.length;
            }

            @Override
            public int getCustomerNumber(int index) {
                return index + 1;
            }

            @Override
            public int getArrivalTime(int index) {
                return orders[index][0];
            }

            @Override
            public int getDeliveryTime(int index) {
                return orders[index][1];
            }
        };
    }

    // Test 1: Normal assignment using the problem statement's example
    @Test
    void shouldAssignOrdersCorrectly() {
        int[][] orders = {
                {1, 10},
                {4, 20},
                {15, 5},
                {22, 20},
                {24, 10},
                {25, 10}
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 2, AssignmentStatus.ASSIGNED),
                new AssignmentResult(3, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(4, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(5, 2, AssignmentStatus.ASSIGNED),
                new AssignmentResult(6, null, AssignmentStatus.NO_DRIVER_AVAILABLE)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 2));
    }

    // Test 2: Lowest-index available driver should be selected
    @Test
    void shouldAssignLowestIndexAvailableDriver() {
        int[][] orders = {
                {0, 5},
                {0, 5},
                {5, 10}
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 2, AssignmentStatus.ASSIGNED),
                new AssignmentResult(3, 1, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 2));
    }

    // Test 3: Driver should be available when delivery finishes
    // exactly at the next order's arrival time
    @Test
    void shouldAssignDriverAtExactAvailabilityTime() {
        int[][] orders = {
                {0, 10},
                {10, 5}
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 1, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 1));
    }

    // Test 4: No driver should be assigned when all are busy
    @Test
    void shouldReturnNoFoodWhenAllDriversAreBusy() {
        int[][] orders = {
                {0, 10},
                {1, 10},
                {2, 5}
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 2, AssignmentStatus.ASSIGNED),
                new AssignmentResult(3, null, AssignmentStatus.NO_DRIVER_AVAILABLE)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 2));
    }

    // Test 5: Assignment with only one driver
    @Test
    void shouldHandleSingleDriver() {
        int[][] orders = {
                {0, 5},
                {1, 5},
                {5, 3}
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, null, AssignmentStatus.NO_DRIVER_AVAILABLE),
                new AssignmentResult(3, 1, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 1));
    }

    // Test 6: No customers
    @Test
    void shouldHandleZeroCustomers() {
        int[][] orders = {};

        List<AssignmentResult> result = service.assignOrders(toOrderInput(orders), 2);

        assertTrue(result.isEmpty());
    }

    // Test 7: Zero delivery time
    @Test
    void shouldHandleZeroDeliveryTime() {
        int[][] orders = {
                {0, 0},
                {0, 0},
                {0, 5}
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(3, 1, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 1));
    }

    // Test 8: Multiple drivers become available at the same time
    @Test
    void shouldSelectLowestIndexWhenMultipleDriversBecomeAvailable() {
        int[][] orders = {
                {0, 10},
                {0, 10},
                {10, 5}
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 2, AssignmentStatus.ASSIGNED),
                new AssignmentResult(3, 1, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 2));
    }

    // Test 9: All orders have the same arrival time
    @Test
    void shouldHandleMultipleOrdersAtSameArrivalTime() {
        int[][] orders = {
                {5, 10},
                {5, 10},
                {5, 10},
                {5, 10}
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 2, AssignmentStatus.ASSIGNED),
                new AssignmentResult(3, null, AssignmentStatus.NO_DRIVER_AVAILABLE),
                new AssignmentResult(4, null, AssignmentStatus.NO_DRIVER_AVAILABLE)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 2));
    }

    // Test 10: Unsorted input, the later order is listed first.
    // Without sorting, C1 (arrives at 10) would take D1 until 15 and C2 (arrives at 1) would get "No Food".
    @Test
    void shouldProcessOrdersChronologicallyWhenInputIsUnsorted() {
        int[][] orders = {
                {10, 5},   // C1
                {1, 5}     // C2
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 1, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 1));
    }

    // Test 11: Unsorted input where a driver finishes exactly when the next order (by time) arrives
    @Test
    void shouldAssignDriverAtExactAvailabilityTimeWhenInputIsUnsorted() {
        int[][] orders = {
                {10, 5},   // C1
                {0, 10}    // C2, finishes at 10, exactly when C1 arrives
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 1, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 1));
    }

    // Test 12: The problem statement's example, fed in reverse order
    @Test
    void shouldAssignCorrectlyWhenProblemStatementExampleIsReversed() {
        int[][] orders = {
                {25, 10},  // C1
                {24, 10},  // C2
                {22, 20},  // C3
                {15, 5},   // C4
                {4, 20},   // C5
                {1, 10}    // C6
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, null, AssignmentStatus.NO_DRIVER_AVAILABLE),
                new AssignmentResult(2, 2, AssignmentStatus.ASSIGNED),
                new AssignmentResult(3, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(4, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(5, 2, AssignmentStatus.ASSIGNED),
                new AssignmentResult(6, 1, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 2));
    }

    // Test 13: Orders with the same arrival time keep their input order,
    // so the lower customer number gets the lower-numbered driver
    @Test
    void shouldKeepInputOrderForTiesWhenInputIsUnsorted() {
        int[][] orders = {
                {5, 10},   // C1
                {1, 2},    // C2, processed first
                {5, 10}    // C3, ties with C1
        };

        List<AssignmentResult> expected = List.of(
                new AssignmentResult(1, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(2, 1, AssignmentStatus.ASSIGNED),
                new AssignmentResult(3, 2, AssignmentStatus.ASSIGNED)
        );

        assertEquals(expected, service.assignOrders(toOrderInput(orders), 2));
    }

    // Test 14: Results stay in customer order (C1, C2, ...) even though processing order differs
    @Test
    void shouldReturnResultsInCustomerOrderWhenInputIsUnsorted() {
        int[][] orders = {
                {30, 1},
                {10, 1},
                {20, 1},
                {0, 1}
        };

        List<AssignmentResult> result = service.assignOrders(toOrderInput(orders), 1);

        assertEquals(4, result.size());
        for (int i = 0; i < result.size(); i++) {
            assertEquals(i + 1, result.get(i).customerNumber());
        }
    }
}
