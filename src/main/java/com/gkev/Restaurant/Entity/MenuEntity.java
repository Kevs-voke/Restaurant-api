package com.gkev.Restaurant.Entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("menu")
@Getter @Setter
public class MenuEntity {
    @Id
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean availability;
    @Column("category_id")
    private Long categoryId;
    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("updated_at")
    private LocalDateTime updatedAt;

}

