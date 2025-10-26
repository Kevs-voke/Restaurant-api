package com.gkev.Restaurant.Controller;

import com.gkev.Restaurant.DTO.MenuDTO;
import com.gkev.Restaurant.DTO.MenuResponseDTO;
import com.gkev.Restaurant.DTO.NewMenuDTO;
import com.gkev.Restaurant.Service.Interface.MenuService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final MenuService menuService;
    public AdminController(MenuService menuService){
            this.menuService = menuService;
        }


    @PostMapping("/createMenu")
    public Mono<ResponseEntity<MenuResponseDTO>> createMenu(@Valid @RequestBody Mono<NewMenuDTO> newMenuMono){
        return newMenuMono
                .flatMap(menuService::createMenu)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }
}


