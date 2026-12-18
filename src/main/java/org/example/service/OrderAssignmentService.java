package org.example.service;


import java.util.*;

public class OrderAssignmentService {

    public List<AssignmentResult> assignOrders(OrderInput orders, int numberOfDrivers) {
        int n = orders.size();
        Integer[] processingOrder = new Integer[n];
        for (int i = 0; i < n; i++) {
            processingOrder[i] = i;
        }
        Arrays.sort(processingOrder, Comparator.comparingInt(orders::getArrivalTime));

        AssignmentResult[] results = new AssignmentResult[n];
        int[] driverAvailability = new int[numberOfDrivers];

        for (int index : processingOrder) {
            results[index] = assignOrder(
                    orders.getArrivalTime(index),
                    orders.getDeliveryTime(index),
                    orders.getCustomerNumber(index),
                    driverAvailability);
        }
        return new ArrayList<>(Arrays.asList(results));
    }

    private AssignmentResult assignOrder(int arrivalTime, int deliveryTime, int customerId, int[] driverAvailability) {

        OptionalInt availableDriver = findAvailableDriver(arrivalTime, driverAvailability);

        if (availableDriver.isEmpty()) {
            return new AssignmentResult(customerId, null, AssignmentStatus.NO_DRIVER_AVAILABLE);
        }

        driverAvailability[availableDriver.getAsInt()] = arrivalTime + deliveryTime;
        return new AssignmentResult(customerId, availableDriver.getAsInt() + 1, AssignmentStatus.ASSIGNED);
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
