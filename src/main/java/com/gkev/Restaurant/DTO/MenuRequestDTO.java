package com.gkev.Restaurant.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record MenuRequestDTO(@NotBlank(message = "mealTime is required")
                            String mealTime) {
}
