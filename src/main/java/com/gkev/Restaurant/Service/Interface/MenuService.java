package com.gkev.Restaurant.Service.Interface;

import com.gkev.Restaurant.DTO.MenuDTO;
import com.gkev.Restaurant.DTO.MenuRequestDTO;
import com.gkev.Restaurant.DTO.MenuResponseDTO;
import com.gkev.Restaurant.DTO.NewMenuDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public interface MenuService {

    Flux<MenuResponseDTO> getMenuItems( MenuRequestDTO requestDTO);
    Mono<MenuResponseDTO> createMenu(NewMenuDTO newMenu);

}
