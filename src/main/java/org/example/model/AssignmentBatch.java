package org.example.model;


import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "assignment_batches")
public class AssignmentBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int numberOfDrivers;

    @OneToMany(mappedBy = "batch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Driver> drivers = new ArrayList<>();

    @OneToMany(mappedBy = "batch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerOrder> orders = new ArrayList<>();

    protected AssignmentBatch() {
    }

    public AssignmentBatch(int numberOfDrivers) {
        this.numberOfDrivers = numberOfDrivers;
    }

    public void addDriver(Driver driver) {
        drivers.add(driver);
        driver.setBatch(this);
    }

    public void addOrder(CustomerOrder order) {
        orders.add(order);
        order.setBatch(this);
    }

    public Long getId() {
        return id;
    }

    public int getNumberOfDrivers() {
        return numberOfDrivers;
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<CustomerOrder> getOrders() {
        return orders;
    }
}
