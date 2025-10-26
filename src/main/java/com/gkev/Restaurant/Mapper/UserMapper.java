package com.gkev.Restaurant.Mapper;

import com.gkev.Restaurant.DTO.UserDTO;
import com.gkev.Restaurant.Entity.UsersEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UsersEntity toUsersEntity(UserDTO dto) {
        UsersEntity user = new UsersEntity();
        user.setUsername(dto.username());
        user.setFirstName(dto.firstName());
        user.setLastName(dto.lastName());
        user.setSurname(dto.surname());
        user.setEmail(dto.email());
        user.setPhoneNumber(dto.phoneNumber());
        return user;
    }
}
