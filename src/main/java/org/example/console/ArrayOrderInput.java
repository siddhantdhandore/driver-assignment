package org.example.console;

import org.example.service.OrderInput;

public class ArrayOrderInput implements OrderInput {

    private final int[][] orders;

    public ArrayOrderInput(int[][] orders) {
        this.orders = orders;
    }

    @Override
    public int size() {
        return orders.length;
    }

    @Override
    public int getCustomerNumber(int index) {
        return index + 1;
    }

    @Override
    public int getArrivalTime(int index) {
        return orders[index][0];
    }

    @Override
    public int getDeliveryTime(int index) {
        return orders[index][1];
    }
}