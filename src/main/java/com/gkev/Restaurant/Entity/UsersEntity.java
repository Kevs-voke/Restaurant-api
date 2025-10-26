package com.gkev.Restaurant.Entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;




@Table("users")
@Getter
@Setter
public class UsersEntity {

    @Id
    private Long id;

    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String Surname;
    private String email;
    private String phoneNumber;

}
