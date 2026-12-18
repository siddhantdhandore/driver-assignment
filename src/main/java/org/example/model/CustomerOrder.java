package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "customer_orders",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_order_batch_customer",
                columnNames = {"batch_id", "customer_number"}
        )
)
public class CustomerOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int customerNumber;

    @Column(nullable = false)
    private int arrivalTime;

    @Column(nullable = false)
    private int deliveryTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    private Driver driver;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private AssignmentBatch batch;

    protected CustomerOrder() {
    }

    public CustomerOrder(int customerNumber, int arrivalTime, int deliveryTime,
                         Driver driver) {
        this.customerNumber = customerNumber;
        this.arrivalTime = arrivalTime;
        this.deliveryTime = deliveryTime;
        this.driver = driver;
    }

    void setBatch(AssignmentBatch batch) {
        this.batch = batch;
    }

    public int getCustomerNumber() {
        return customerNumber;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public int getDeliveryTime() {
        return deliveryTime;
    }

    public Driver getDriver() {
        return driver;
    }
}
