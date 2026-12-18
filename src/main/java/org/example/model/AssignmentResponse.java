package org.example.model;

import java.util.List;

public record AssignmentResponse(
        Long assignmentId,
        int numberOfDrivers,
        int numberOfCustomers,
        List<OrderAssignmentResponse> orders
) {
}
