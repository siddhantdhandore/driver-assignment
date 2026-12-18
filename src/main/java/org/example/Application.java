package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] input1 = scan.nextLine()
                .split(",");
        int numberOfCustomers = Integer.parseInt(input1[0].trim());
        int numberOfDrivers = Integer.parseInt(input1[1].trim());


        List<List<Integer>> orders = new ArrayList<>();
        for (int i = 0; i < numberOfCustomers; i++) {
            String[] input = scan.nextLine()
                    .split(",");
            int orderArrivalTime = Integer.parseInt(input[0].trim());
            int orderDeliveryTime = Integer.parseInt(input[1].trim());
            orders.add(List.of(orderArrivalTime, orderDeliveryTime));
        }

        List<String> output = assignOrders(orders, numberOfDrivers);
        output.forEach(System.out::println);

    }

    public static List<String> assignOrders(List<List<Integer>> orders, int numberOfDrivers) {
        List<String> orderResponses = new ArrayList<>();
        int[] driverAvailabilityArray = new int[numberOfDrivers];

        for (int i = 0; i < orders.size(); i++) {
            String orderResponse = getOrderResponse(orders.get(i), i + 1, driverAvailabilityArray);
            orderResponses.add(orderResponse);
        }
        return orderResponses;
    }

    public static String getOrderResponse(List<Integer> order, int orderId, int[] driverAvailabilityArray) {
        int orderArrivalTime = order.get(0);
        int orderDeliveryTime = order.get(1);

        for (int j = 0; j < driverAvailabilityArray.length; j++) {
            int driverAvailabilityTime = driverAvailabilityArray[j];
            if (orderArrivalTime >= driverAvailabilityTime) {
                driverAvailabilityArray[j] = orderArrivalTime + orderDeliveryTime;
                return String.format("C%d - D%d", orderId, j + 1);
            }
        }

        return String.format("C%d - No Food :-(", orderId);

    }

}