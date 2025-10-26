package com.gkev.Restaurant.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MenuDTO(
        String name,
        String description,
        BigDecimal price,
        String category,
        boolean availability,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) { }
