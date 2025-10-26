package com.gkev.Restaurant.DTO;


public record MenuResponseDTO(
        String name,
        String description,
        java.math.BigDecimal price,
        Boolean availability,
        String categoryName
) { }
