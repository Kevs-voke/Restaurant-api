package com.gkev.Restaurant.Repository;

import com.gkev.Restaurant.Entity.UserRoleEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;

public interface UserRoleRepo extends R2dbcRepository<UserRoleEntity, Long> {
    Flux<UserRoleEntity> findByUserId(Long userId);
}
