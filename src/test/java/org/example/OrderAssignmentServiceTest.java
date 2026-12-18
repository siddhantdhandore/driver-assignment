package org.example;


import org.example.service.OrderAssignmentService;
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

        List<String> expected = List.of(
                "C1 - D1",
                "C2 - D2",
                "C3 - D1",
                "C4 - D1",
                "C5 - D2",
                "C6 - No Food :-("
        );

        assertEquals(expected, service.assignOrders(orders, 2));
    }

    // Test 2: Lowest-index available driver should be selected
    @Test
    void shouldAssignLowestIndexAvailableDriver() {

        int[][] orders = {
                {0, 5},
                {0, 5},
                {5, 10}
        };

        List<String> expected = List.of(
                "C1 - D1",
                "C2 - D2",
                "C3 - D1"
        );

        assertEquals(expected, service.assignOrders(orders, 2));
    }

    // Test 3: Driver should be available when delivery finishes
    // exactly at the next order's arrival time
    @Test
    void shouldAssignDriverAtExactAvailabilityTime() {

        int[][] orders = {
                {0, 10},
                {10, 5}
        };

        List<String> expected = List.of(
                "C1 - D1",
                "C2 - D1"
        );

        assertEquals(expected, service.assignOrders(orders, 1));
    }

    // Test 4: No driver should be assigned when all are busy
    @Test
    void shouldReturnNoFoodWhenAllDriversAreBusy() {

        int[][] orders = {
                {0, 10},
                {1, 10},
                {2, 5}
        };

        List<String> expected = List.of(
                "C1 - D1",
                "C2 - D2",
                "C3 - No Food :-("
        );

        assertEquals(expected, service.assignOrders(orders, 2));
    }

    // Test 5: Assignment with only one driver
    @Test
    void shouldHandleSingleDriver() {

        int[][] orders = {
                {0, 5},
                {1, 5},
                {5, 3}
        };

        List<String> expected = List.of(
                "C1 - D1",
                "C2 - No Food :-(",
                "C3 - D1"
        );

        assertEquals(expected, service.assignOrders(orders, 1));
    }

    // Test 6: No customers
    @Test
    void shouldHandleZeroCustomers() {

        int[][] orders = {};

        List<String> result = service.assignOrders(orders, 2);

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

        List<String> expected = List.of(
                "C1 - D1",
                "C2 - D1",
                "C3 - D1"
        );

        assertEquals(expected, service.assignOrders(orders, 1));
    }

    // Test 8: Multiple drivers become available at the same time
    @Test
    void shouldSelectLowestIndexWhenMultipleDriversBecomeAvailable() {

        int[][] orders = {
                {0, 10},
                {0, 10},
                {10, 5}
        };

        List<String> expected = List.of(
                "C1 - D1",
                "C2 - D2",
                "C3 - D1"
        );

        assertEquals(expected, service.assignOrders(orders, 2));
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

        List<String> expected = List.of(
                "C1 - D1",
                "C2 - D2",
                "C3 - No Food :-(",
                "C4 - No Food :-("
        );

        assertEquals(expected, service.assignOrders(orders, 2));
    }
}
