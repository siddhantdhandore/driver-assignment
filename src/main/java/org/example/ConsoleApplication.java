package org.example;


import org.example.console.ArrayOrderInput;
import org.example.console.ConsoleHelper;
import org.example.service.AssignmentResult;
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

            int[][] orders = ConsoleHelper.readOrders(scanner, numberOfCustomers);

            OrderAssignmentService service = new OrderAssignmentService();
            ArrayOrderInput orderInput = new ArrayOrderInput(orders);
            List<AssignmentResult> result = service.assignOrders(orderInput, numberOfDrivers);

            ConsoleHelper.print(result);


        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }




}
