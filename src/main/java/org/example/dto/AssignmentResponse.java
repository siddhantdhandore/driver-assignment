package org.example.dto;

import java.util.List;
import java.util.UUID;

public record AssignmentResponse(
        UUID batchId,
        int numberOfDrivers,
        int numberOfCustomers,
        List<OrderAssignmentResponse> orders
) {
}
