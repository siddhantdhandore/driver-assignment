package org.example.service;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

public class OrderAssignmentService {

    public List<String> assignOrders(int[][] orders, int numberOfDrivers) {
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

        OptionalInt availableDriver = findAvailableDriver(arrivalTime, driverAvailability);

        if (availableDriver.isEmpty()) {
            return String.format("C%d - No Food :-(", orderId);
        }

        driverAvailability[availableDriver.getAsInt()] = arrivalTime + deliveryTime;

        return String.format("C%d - D%d", orderId, availableDriver.getAsInt() + 1);
    }

    private OptionalInt findAvailableDriver(int arrivalTime, int[] driverAvailability) {

        for (int i = 0; i < driverAvailability.length; i++) {
            if (arrivalTime >= driverAvailability[i]) {
                return OptionalInt.of(i);
            }
        }

        return OptionalInt.empty();
    }

}
