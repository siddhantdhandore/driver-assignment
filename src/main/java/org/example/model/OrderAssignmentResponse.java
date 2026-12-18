package org.example.model;

public record OrderAssignmentResponse(
        int customerNumber,
        String assignment
) {
}