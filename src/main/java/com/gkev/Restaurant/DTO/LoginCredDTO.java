package com.gkev.Restaurant.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record LoginCredDTO(@NotBlank(message = "Username is required")
                         @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
                         @Pattern(regexp = "^[a-zA-Z0-9._-]+$", message = "Username contains invalid characters")
                        String username,
                           @NotBlank(message = "Password is required")
                        String password) {
}
