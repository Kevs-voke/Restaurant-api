package com.gkev.Restaurant.Controller;


import com.gkev.Restaurant.DTO.MenuRequestDTO;
import com.gkev.Restaurant.DTO.MenuResponseDTO;
import com.gkev.Restaurant.Service.Interface.MenuService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final MenuService menuService;
    public CustomerController(MenuService menuService){
        this.menuService = menuService;
    }

   @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/menu")
    public Mono<ResponseEntity<Flux<MenuResponseDTO>>> getMenu(@Valid @ModelAttribute MenuRequestDTO requestDTO) {
        Flux<MenuResponseDTO> menu = menuService.getMenuItems(requestDTO).cache();
        return menu.hasElements()
                .map(hasItems -> hasItems ? ResponseEntity.ok(menu) : ResponseEntity.noContent().build()
                );
    }

//    public Mono<ResponseEntity<OrderResponseDTO>> makeOrder(@RequestBody OrderRequestDTO orderRequestDTO){
//
//    }

}
