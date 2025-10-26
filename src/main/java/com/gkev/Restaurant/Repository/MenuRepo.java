package com.gkev.Restaurant.Repository;

import com.gkev.Restaurant.Entity.MenuEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface MenuRepo extends ReactiveCrudRepository<MenuEntity, Long> {
    Flux<MenuEntity> findByCategoryId(long categoryId);
}
