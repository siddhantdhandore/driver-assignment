package org.example.web.model;

import org.example.service.OrderInput;
import org.example.web.dto.OrderRequest;

import java.util.List;

public class ListOrderInput implements OrderInput {

    private final List<OrderRequest> orders;

    public ListOrderInput(List<OrderRequest> orders) {
        this.orders = orders;
    }

    @Override
    public int size() {
        return orders.size();
    }

    @Override
    public int getCustomerNumber(int index) {
        return index + 1;
    }

    @Override
    public int getArrivalTime(int index) {
        return orders.get(index).arrivalTime();
    }

    @Override
    public int getDeliveryTime(int index) {
        return orders.get(index).deliveryTime();
    }
}