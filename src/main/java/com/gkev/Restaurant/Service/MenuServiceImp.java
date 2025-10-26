package com.gkev.Restaurant.Service;


import com.gkev.Restaurant.DTO.MenuRequestDTO;
import com.gkev.Restaurant.DTO.MenuResponseDTO;
import com.gkev.Restaurant.DTO.NewMenuDTO;
import com.gkev.Restaurant.Entity.MenuEntity;
import com.gkev.Restaurant.Mapper.MenuDtoMapper;
import com.gkev.Restaurant.Repository.MenuCategoryRepo;
import com.gkev.Restaurant.Repository.MenuRepo;
import com.gkev.Restaurant.Service.Interface.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.transaction.reactive.TransactionalOperator;

@Service
public class MenuServiceImp implements MenuService {

    @Autowired
    private MenuDtoMapper mapper;

    @Autowired
    private MenuRepo menuRepo;
    @Autowired
    private MenuCategoryRepo categoryRepo;
    @Autowired
    private  TransactionalOperator transactionalOperator;
    @Override
    public Flux<MenuResponseDTO> getMenuItems(MenuRequestDTO requestDTO) {
        return categoryRepo.findByName(requestDTO.mealTime())
                .flatMapMany(category ->
                        menuRepo.findByCategoryId(category.getId())
                                .map(menu -> mapper.toResponse(menu, category.getName()))
                )
                .switchIfEmpty(Flux.empty());
    }

    @Override
    public Mono<MenuResponseDTO> createMenu(NewMenuDTO newMenu) {
        return categoryRepo.getIdByName(newMenu.category())
                .flatMap(categoryId ->
                        transactionalOperator.transactional(
                                saveMenuWithCategory(newMenu, categoryId)
                        )
                );
    }

    private Mono<MenuResponseDTO> saveMenuWithCategory(NewMenuDTO newMenu, Long categoryId) {
        return Mono.defer(() -> {
            MenuEntity menuEntity = mapper.toMenu(newMenu);
            menuEntity.setCategoryId(categoryId);
            return menuRepo.save(menuEntity)
                    .map(entity -> mapper.toResponse(entity));

        });
    }


}
