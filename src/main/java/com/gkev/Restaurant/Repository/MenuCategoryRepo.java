package com.gkev.Restaurant.Repository;

import com.gkev.Restaurant.Entity.MenuCategoryEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface MenuCategoryRepo extends ReactiveCrudRepository<MenuCategoryEntity, Long> {
    Mono<MenuCategoryEntity> findByName(String name);

    @Query("SELECT id FROM category WHERE name = :name")
    Mono<Long> getIdByName(String name);
}
