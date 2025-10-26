package com.gkev.Restaurant.Repository;

import com.gkev.Restaurant.Entity.RolesEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RoleRepo extends R2dbcRepository<RolesEntity, Long> {
    Mono<RolesEntity> findById(Long id);

    Mono<RolesEntity>findByName(String upperCase);
}
