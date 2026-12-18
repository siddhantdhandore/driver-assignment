package org.example.service;

public record AssignmentResult(
        int customerNumber,
        Integer driverNumber,
        AssignmentStatus status
) {}