package org.example.service;


import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

public class OrderAssignmentService {

    public List<AssignmentResult> assignOrders(OrderInput orders, int numberOfDrivers) {
        List<AssignmentResult> responses = new ArrayList<>();
        int[] driverAvailability = new int[numberOfDrivers];
        if (orders == null){
            return null;
        }
        for (int i = 0; i < orders.size(); i++) {
            AssignmentResult response = assignOrder(orders.getArrivalTime(i), orders.getDeliveryTime(i), orders.getCustomerNumber(i), driverAvailability);
            responses.add(response);
        }

        return responses;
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
