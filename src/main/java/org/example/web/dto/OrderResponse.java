package org.example.web.dto;

import org.example.service.AssignmentStatus;

public record OrderResponse(
        String customerNumber,
        String assignment,
        Integer arrivalTime,
        Integer deliveryTime,
        AssignmentStatus assignmentStatus
) {
}