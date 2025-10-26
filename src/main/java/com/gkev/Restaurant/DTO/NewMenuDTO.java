package com.gkev.Restaurant.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record NewMenuDTO(@NotBlank(message = "Name is required")
                         String name,

                         @Size(max = 255, message = "Description must be 255 characters or less")
                         String description,

                         @NotNull(message = "Price is required")
                         @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than zero")
                         BigDecimal price,

                         @NotBlank(message = "Category is required")
                         String category) {
}
