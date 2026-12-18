package org.example.web.dto;

import jakarta.validation.constraints.Min;

public record OrderRequest(
        @Min(value = 0, message = "arrivalTime cannot be negative")
        int arrivalTime,

        @Min(value = 0, message = "deliveryTime cannot be negative")
        int deliveryTime
) {
}
