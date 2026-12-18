package org.example;


import org.example.service.OrderAssignmentService;

import java.util.List;
import java.util.Scanner;

public class ConsoleApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            String[] config = scanner.nextLine().split(",");

            int numberOfCustomers = Integer.parseInt(config[0].trim());
            int numberOfDrivers = Integer.parseInt(config[1].trim());

            int[][] orders = readOrders(scanner, numberOfCustomers);

            OrderAssignmentService service = new OrderAssignmentService();

            List<List<Integer>> output = service.assignOrders(orders, numberOfDrivers);

            printAssignments(output);

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void printAssignments(List<List<Integer>> output) {
        output.forEach(x -> {
            String message = "C"+x.get(0) + " - " + ((x.get(1) == null) ? "No Food :-(" : x.get(1));
            System.out.println(message);
        });
    }

    private static int[][] readOrders(Scanner scanner, int numberOfCustomers) {
        int[][] orders = new int[numberOfCustomers][2];
        for (int i = 0; i < numberOfCustomers; i++) {

            String[] input = scanner.nextLine().split(",");

            int arrivalTime = Integer.parseInt(input[0].trim());
            int deliveryTime = Integer.parseInt(input[1].trim());

            validateOrderTimes(arrivalTime, deliveryTime);

            orders[i][0] = arrivalTime;
            orders[i][1] = deliveryTime;
        }
        return orders;
    }

    private static void validateOrderTimes(int arrivalTime, int deliveryTime) {

        if (arrivalTime < 0 || deliveryTime < 0) {
            throw new IllegalArgumentException("Arrival and delivery times cannot be negative");
        }
    }
}
