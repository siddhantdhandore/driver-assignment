package org.example.dto;

public record OrderAssignmentResponse(
        int customerNumber,
        String assignment
) {
}