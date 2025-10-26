package com.gkev.Restaurant.Mapper;

import com.gkev.Restaurant.DTO.MenuResponseDTO;
import com.gkev.Restaurant.DTO.NewMenuDTO;
import com.gkev.Restaurant.Entity.MenuCategoryEntity;
import com.gkev.Restaurant.Entity.MenuEntity;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.math.BigDecimal;

@Component
public class MenuDtoMapper {

//    public MenuResponseDTO toResponse(MenuEntity menu, String categoryName) {
//        return new MenuResponseDTO(
//                menu.getName(),
//                menu.getDescription(),
//                menu.getPrice(),
//                menu.getAvailability(),
//                categoryName
//        );
//    }
    public MenuEntity toMenu(NewMenuDTO newMenuDTO){
       MenuEntity menuEntity = new MenuEntity();
       menuEntity.setName(newMenuDTO.name());
       menuEntity.setDescription(newMenuDTO.description());
       menuEntity.setPrice(newMenuDTO.price());
       return menuEntity;

    }
    public MenuResponseDTO toResponse(MenuEntity menu) {
        return new MenuResponseDTO(
                menu.getName(),
                menu.getDescription(),
                menu.getPrice(),
                menu.getAvailability(),
                menu.getDescription()
        );
    }


    public MenuResponseDTO toResponse(MenuEntity menu, String categoryName) {
        return new MenuResponseDTO(
                menu.getName(),
                menu.getDescription(),
                menu.getPrice(),
                menu.getAvailability(),
                categoryName
        );
    }


}
