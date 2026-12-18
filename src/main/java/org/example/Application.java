package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] input1 = scan.nextLine().split(",");
        int numberOfCustomers = Integer.parseInt(input1[0]);
        int numberOfDrivers = Integer.parseInt(input1[1]);


        List<List<Integer>> orders = new ArrayList<>();
        for (int i = 0; i < numberOfCustomers; i++) {
            String[] input = scan.nextLine().split(",");
            int orderArrivalTime = Integer.parseInt(input[0]);
            int orderDeliveryTime = Integer.parseInt(input[1]);
            orders.add(List.of(orderArrivalTime, orderDeliveryTime));
        }

        assignOrders(orders, numberOfDrivers);

    }

    public static void assignOrders(List<List<Integer>> orders, int numberOfDrivers) {

        PriorityQueue<int[]> driverQueue = getDriverQueue(numberOfDrivers);

        for (int i = 0; i < orders.size(); i++) {
            List<Integer> order = orders.get(i);
            int orderArrivalTime = order.get(0);
            int orderTravelTime = order.get(1);

            int[] earliestDriver = driverQueue.peek();
            if (earliestDriver != null && orderArrivalTime >= earliestDriver[0]) {
                driverQueue.poll();
                int driverId = earliestDriver[1];
                System.out.printf("C%d - D%d%n", i + 1, driverId);

                earliestDriver[0] = orderArrivalTime + orderTravelTime;
                driverQueue.add(earliestDriver);
            } else {
                System.out.printf("C%d - No Food :-(%n", i + 1);
            }
        }
    }

    public static PriorityQueue<int[]> getDriverQueue(int numberOfDrivers) {
        PriorityQueue<int[]> driverQueue = new PriorityQueue<>(Application::compare);
        for (int i = 0; i < numberOfDrivers; i++) {
            driverQueue.add(new int[]{0, (i + 1)});
        }
        return driverQueue;
    }

    public static int compare(int[] a, int[] b) {
        if (a[0] < b[0] || a[0] == b[0] && a[1] < b[1]) {
            return -1;
        } else if (a[0] > b[0] || a[0] == b[0] && a[1] > b[1]) {
            return 1;
        }
        return 0;
    }

}