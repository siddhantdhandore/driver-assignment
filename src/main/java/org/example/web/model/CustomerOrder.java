package org.example.web.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.service.AssignmentStatus;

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

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private AssignmentBatch batch;

    @Column(name = "customer_number", nullable = false)
    private Integer customerNumber;

    @Column(name = "arrival_time", nullable = false)
    private Integer arrivalTime;

    @Column(name = "delivery_time", nullable = false)
    private Integer deliveryTime;

    @Column(name = "driver_number") // driver can be null
    private Integer driverNumber;

    @Column(name = "assignment_status") // status can be null if needed
    @Enumerated(EnumType.STRING)
    private AssignmentStatus assignmentStatus;
}