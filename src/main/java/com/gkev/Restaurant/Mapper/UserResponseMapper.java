package com.gkev.Restaurant.Mapper;

import com.gkev.Restaurant.DTO.UserResponseDTO;
import com.gkev.Restaurant.Entity.UsersEntity;
import org.springframework.stereotype.Component;

@Component
public class UserResponseMapper {

    public static UserResponseDTO toUserResponseDTO(UsersEntity user) {
        return new UserResponseDTO(
                user.getUsername(),
                user.getEmail()
        );
    }
}
