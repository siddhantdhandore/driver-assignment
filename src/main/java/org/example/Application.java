package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] input1 = scan.nextLine().split(",");
        int numberOfCustomers = Integer.parseInt(input1[0].trim());
        int numberOfDrivers = Integer.parseInt(input1[1].trim());


        List<List<Integer>> orders = new ArrayList<>();
        for (int i = 0; i < numberOfCustomers; i++) {
            String[] input = scan.nextLine().split(",");
            int orderArrivalTime = Integer.parseInt(input[0].trim());
            int orderDeliveryTime = Integer.parseInt(input[1].trim());
            orders.add(List.of(orderArrivalTime, orderDeliveryTime));
        }

        List<String> output = assignOrders(orders, numberOfDrivers);
        output.forEach(System.out::println);

    }

    public static List<String> assignOrders(List<List<Integer>> orders, int numberOfDrivers) {
        List<String> output = new ArrayList<>();
        int[] availableAt = new int[numberOfDrivers];

        for (int i = 0; i < orders.size(); i++) {
            List<Integer> order = orders.get(i);
            int orderArrivalTime = order.get(0);
            int orderDeliveryTime = order.get(1);

            boolean driverAssigned = false;
            for (int j = 0; j < availableAt.length; j++) {
                int driverAvailabilityTime = availableAt[j];
                if (orderArrivalTime >= driverAvailabilityTime) {
                    availableAt[j] = orderArrivalTime + orderDeliveryTime;
                    output.add(String.format("C%d - D%d%n", i + 1, j + 1));
                    driverAssigned = true;
                    break;
                }
            }

            if (!driverAssigned) {
                output.add(String.format("C%d - No Food :-(%n", i + 1));
            }
        }
        return output;
    }

}