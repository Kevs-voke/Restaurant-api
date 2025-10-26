package com.gkev.Restaurant.DTO;

import com.gkev.Restaurant.Entity.RolesEntity;
import com.gkev.Restaurant.Entity.UsersEntity;

import java.util.List;

public record UserWithRoles(UsersEntity user, List<RolesEntity> roles) {}

