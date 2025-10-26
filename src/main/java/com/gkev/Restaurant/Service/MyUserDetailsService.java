package com.gkev.Restaurant.Service;


import com.gkev.Restaurant.DTO.UserWithRoles;
import com.gkev.Restaurant.Model.UserPrincipal;
import com.gkev.Restaurant.Repository.RoleRepo;
import com.gkev.Restaurant.Repository.UserRepo;
import com.gkev.Restaurant.Repository.UserRoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class MyUserDetailsService implements ReactiveUserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private UserRoleRepo usrRoleRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        return getUserWithRoles(username)
                .switchIfEmpty(Mono.error(new UsernameNotFoundException("User not found")))
                .map(u -> new UserPrincipal(u.user(), u.roles()));
    }

    public Mono<UserWithRoles> getUserWithRoles(String username) {
        return userRepo.findByUsername(username)
                .flatMap(user ->
                        usrRoleRepo.findByUserId(user.getId())
                                .flatMap(userRole ->
                                        roleRepo.findById(userRole.getRoleId())
                                )
                                .collectList()
                                .map(roles -> new UserWithRoles(user, roles))
                );
    }

}

