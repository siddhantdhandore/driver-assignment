package org.example.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

public record AssignmentRequest(
        @PositiveOrZero(message = "number of drivers must be non negative")
        int numberOfDrivers,

        @PositiveOrZero(message = "number of customers must be non negative")
        int numberOfCustomers,

        @NotNull(message = "orders must not be null")
        List<@Valid OrderRequest> orders
) {
}
