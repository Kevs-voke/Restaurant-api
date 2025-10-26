package com.gkev.Restaurant.Controller;

import com.gkev.Restaurant.DTO.UserDTO;
import com.gkev.Restaurant.DTO.LoginCredDTO;
import com.gkev.Restaurant.DTO.UserResponseDTO;
import com.gkev.Restaurant.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    UserService userService;

    @PostMapping("/register")
    public Mono<ResponseEntity<UserResponseDTO>> register(@Valid @RequestBody UserDTO newUser){
       return userService.register(newUser)
               .map(response -> ResponseEntity
                       .status(HttpStatus.CREATED)
                       .body(response));
    }

    @PostMapping("/login")
    public Mono<ResponseEntity<String>> login(@RequestBody LoginCredDTO loginCred){
        return userService.verify(loginCred)
                .map(response -> ResponseEntity
                .status(HttpStatus.OK)
                .body(response));
    }


}
