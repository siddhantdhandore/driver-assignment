package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "drivers",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_driver_batch_number",
                columnNames = {"batch_id", "driver_number"}
        )
)
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int driverNumber;

    @Column(nullable = false)
    private int availableAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private AssignmentBatch batch;

    protected Driver() {
    }

    public Driver(int driverNumber) {
        this.driverNumber = driverNumber;
        this.availableAt = 0;
    }

    void setBatch(AssignmentBatch batch) {
        this.batch = batch;
    }

    public int getDriverNumber() {
        return driverNumber;
    }

    public int getAvailableAt() {
        return availableAt;
    }

    public void setAvailableAt(int availableAt) {
        this.availableAt = availableAt;
    }
}
