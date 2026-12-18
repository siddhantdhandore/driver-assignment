package org.example.service;

public interface OrderInput {

    int size();

    int getCustomerNumber(int index);

    int getArrivalTime(int index);

    int getDeliveryTime(int index);
}