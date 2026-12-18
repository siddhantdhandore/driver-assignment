package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(
        name = "customer_orders",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_order_batch_customer",
                columnNames = {"batch_id", "customer_number"}
        )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private UUID batchId;

    @Column(nullable = false)
    private Integer customerNumber;

    @Column(nullable = false)
    private Integer arrivalTime;

    @Column(nullable = false)
    private Integer deliveryTime;

    @Column() // driver can be null
    private Integer driverNumber;


}
