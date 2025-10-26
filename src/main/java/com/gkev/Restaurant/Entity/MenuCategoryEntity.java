package com.gkev.Restaurant.Entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("category")
@Getter
@Setter
public class MenuCategoryEntity {

    @Id
    private Long id;

    private String name;
    private String description;

}
