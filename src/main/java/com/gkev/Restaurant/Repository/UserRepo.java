package com.gkev.Restaurant.Repository;

import com.gkev.Restaurant.Entity.UsersEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface UserRepo extends ReactiveCrudRepository<UsersEntity, Long> {


    Mono<UsersEntity> findByUsername(String username);
    Mono<Boolean> existsByUsername(String username);
//    @Query("SELECT EXISTS(SELECT 1 FROM users WHERE email = $1)")
    Mono<Boolean> existsByEmail(String email);
    Mono<Boolean> existsByPhoneNumber(String phoneNumber);
}
