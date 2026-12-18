package org.example.console;

import org.example.service.AssignmentResult;

import java.util.List;
import java.util.Scanner;

public class ConsoleHelper {

    public static void print(List<AssignmentResult> assignmentResults) {
        assignmentResults.forEach(result -> {

            String message = "C" + result.customerNumber() + " - " + ((result.driverNumber() == null) ? "No Food :-(" : "D" + result.driverNumber());
            System.out.println(message);
        });
    }

    public static int[][] readOrders(Scanner scanner, int numberOfCustomers) {
        int[][] orders = new int[numberOfCustomers][2];
        for (int i = 0; i < numberOfCustomers; i++) {

            String[] input = scanner.nextLine().split(",");

            validateInputString(input);

            int arrivalTime = Integer.parseInt(input[0].trim());
            int deliveryTime = Integer.parseInt(input[1].trim());

            validateOrderTimes(arrivalTime, deliveryTime);

            orders[i][0] = arrivalTime;
            orders[i][1] = deliveryTime;
        }
        return orders;
    }

    private static void validateInputString(String[] input) {
        if (input.length != 2){
            throw new IllegalArgumentException("Invalid input provided");
        }
    }

    private static void validateOrderTimes(int arrivalTime, int deliveryTime) {

        if (arrivalTime < 0 || deliveryTime < 0) {
            throw new IllegalArgumentException("Arrival and delivery times cannot be negative");
        }
    }
}
