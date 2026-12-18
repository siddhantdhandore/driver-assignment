package org.example;

import java.util.ArrayList;
import java.util.List;

public class OrderAssignmentService {

    public List<String> assignOrders(int[][] orders, int numberOfDrivers) {

        validateInput(orders, numberOfDrivers);

        List<String> responses = new ArrayList<>();

        int[] driverAvailability = new int[numberOfDrivers];

        for (int i = 0; i < orders.length; i++) {
            String response = assignOrder(orders[i], i + 1, driverAvailability);
            responses.add(response);
        }

        return responses;
    }

    private String assignOrder(int[] order, int orderId, int[] driverAvailability) {

        int arrivalTime = order[0];
        int deliveryTime = order[1];

        int availableDriver = findAvailableDriver(arrivalTime, driverAvailability);

        if (availableDriver == -1) {
            return String.format("C%d - No Food :-(", orderId);
        }

        updateDriverAvailability(availableDriver, arrivalTime, deliveryTime, driverAvailability);

        return String.format("C%d - D%d", orderId, availableDriver + 1);
    }

    private int findAvailableDriver(int arrivalTime, int[] driverAvailability) {

        for (int i = 0; i < driverAvailability.length; i++) {
            if (arrivalTime >= driverAvailability[i]) {
                return i;
            }
        }

        return -1;
    }

    private void updateDriverAvailability(
            int driverIndex,
            int arrivalTime,
            int deliveryTime,
            int[] driverAvailability) {

        driverAvailability[driverIndex] = (int) arrivalTime + deliveryTime;
    }

    private void validateInput(int[][] orders, int numberOfDrivers) {

        if (orders == null) {
            throw new IllegalArgumentException(
                    "Orders cannot be null");
        }

        if (numberOfDrivers <= 0) {
            throw new IllegalArgumentException(
                    "Number of drivers must be positive");
        }

        for (int i = 0; i < orders.length; i++) {

            if (orders[i] == null || orders[i].length != 2) {
                throw new IllegalArgumentException(
                        "Invalid order data at index " + i);
            }

            if (orders[i][0] < 0 || orders[i][1] < 0) {
                throw new IllegalArgumentException(
                        "Order times cannot be negative at index " + i);
            }
        }
    }
}
