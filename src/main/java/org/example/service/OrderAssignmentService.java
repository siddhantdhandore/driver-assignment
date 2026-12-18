package org.example.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

@Component
public class OrderAssignmentService {

    public List<List<Integer>> assignOrders(int[][] orders, int numberOfDrivers) {
        List<List<Integer>> responses = new ArrayList<>();
        int[] driverAvailability = new int[numberOfDrivers];

        for (int i = 0; i < orders.length; i++) {
            List<Integer> response = assignOrder(orders[i], i + 1, driverAvailability);
            responses.add(response);
        }

        return responses;
    }

    private List<Integer> assignOrder(int[] order, int orderId, int[] driverAvailability) {

        int arrivalTime = order[0];
        int deliveryTime = order[1];

        OptionalInt availableDriver = findAvailableDriver(arrivalTime, driverAvailability);

        if (availableDriver.isEmpty()) {
            return List.of(orderId, null);
        }

        driverAvailability[availableDriver.getAsInt()] = arrivalTime + deliveryTime;
        return List.of(orderId, availableDriver.getAsInt() + 1);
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
