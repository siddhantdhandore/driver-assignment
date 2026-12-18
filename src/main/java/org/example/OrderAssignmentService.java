package org.example;

import java.util.ArrayList;
import java.util.List;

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

        int availableDriver = findAvailableDriver(arrivalTime, driverAvailability);

        if (availableDriver == -1) {
            return String.format("C%d - No Food :-(", orderId);
        }

        driverAvailability[availableDriver] = arrivalTime + deliveryTime;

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

}
