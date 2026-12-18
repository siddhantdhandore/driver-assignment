package org.example.web.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "assignment_batches")
@Getter
@Setter
@NoArgsConstructor
public class AssignmentBatch {


    @Id
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "batch_id", nullable = false, unique = true, length = 36)
    private UUID batchId;

    @Column(name = "number_of_drivers", nullable = false)
    private Integer numberOfDrivers;

    @Column(name = "number_of_customers", nullable = false)
    private Integer numberOfCustomers;

    @OneToMany(
            mappedBy = "batch",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<CustomerOrder> orders = new ArrayList<>();

    public AssignmentBatch(UUID batchId, Integer numberOfDrivers, Integer numberOfCustomers) {
        this.batchId = batchId;
        this.numberOfDrivers = numberOfDrivers;
        this.numberOfCustomers = numberOfCustomers;
    }

    // Helper method to keep both sides of the relationship in sync
    public void addOrder(CustomerOrder order) {
        orders.add(order);
        order.setBatch(this);
    }
}