package org.example;


import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            int[] configuration = readConfiguration(scanner);

            int numberOfCustomers = configuration[0];
            int numberOfDrivers = configuration[1];

            int[][] orders = readOrders(scanner, numberOfCustomers);

            OrderAssignmentService service = new OrderAssignmentService();

            List<String> output = service.assignOrders(orders, numberOfDrivers);

            output.forEach(System.out::println);

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static int[] readConfiguration(Scanner scanner) {

        if (!scanner.hasNextLine()) {
            throw new IllegalArgumentException("Missing configuration input");
        }

        String[] input = scanner.nextLine().split(",");

        if (input.length != 2) {
            throw new IllegalArgumentException(
                    "Expected input: numberOfCustomers,numberOfDrivers");
        }

        int numberOfCustomers = parseInteger(input[0], "Customer count");
        int numberOfDrivers = parseInteger(input[1], "Driver count");

        validateCustomerCount(numberOfCustomers);
        validateDriverCount(numberOfDrivers);

        return new int[]{numberOfCustomers, numberOfDrivers};
    }

    private static int[][] readOrders(
            Scanner scanner, int numberOfCustomers) {

        int[][] orders = new int[numberOfCustomers][2];

        for (int i = 0; i < numberOfCustomers; i++) {

            if (!scanner.hasNextLine()) {
                throw new IllegalArgumentException(
                        "Missing input for order " + (i + 1));
            }

            String[] input = scanner.nextLine().split(",");

            if (input.length != 2) {
                throw new IllegalArgumentException(
                        "Order " + (i + 1) + " must contain arrival and delivery time");
            }

            int arrivalTime = parseInteger(
                    input[0], "Arrival time for order " + (i + 1));

            int deliveryTime = parseInteger(
                    input[1], "Delivery time for order " + (i + 1));

            validateOrderTimes(arrivalTime, deliveryTime);

            orders[i][0] = arrivalTime;
            orders[i][1] = deliveryTime;
        }

        return orders;
    }

    private static int parseInteger(String value, String fieldName) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    fieldName + " must be a valid integer");
        }
    }

    private static void validateCustomerCount(int count) {
        if (count < 0) {
            throw new IllegalArgumentException(
                    "Customer count cannot be negative");
        }
    }

    private static void validateDriverCount(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(
                    "Driver count must be greater than zero");
        }
    }

    private static void validateOrderTimes(
            int arrivalTime, int deliveryTime) {

        if (arrivalTime < 0 || deliveryTime < 0) {
            throw new IllegalArgumentException(
                    "Arrival and delivery times cannot be negative");
        }
    }
}
