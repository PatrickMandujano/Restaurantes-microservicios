package com.restaurante.equipoRest.restaurante_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.restaurante.equipoRest.restaurante_service.dto.MenuItemDTO;
import com.restaurante.equipoRest.restaurante_service.exception.RestauranteNotFoundException;
import com.restaurante.equipoRest.restaurante_service.model.MenuItem;
import com.restaurante.equipoRest.restaurante_service.model.Restaurante;
import com.restaurante.equipoRest.restaurante_service.repository.MenuItemRepository;
import com.restaurante.equipoRest.restaurante_service.repository.RestauranteRepository;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MenuItemService {
    private final MenuItemRepository menuItemRepository;
    private final FileStorageService imageService;
    private final RestauranteRepository restauranteRepository;

    @Value("${app.base-url}")
    private String baseUrl;

    @Cacheable(value = "menuItems", key = "#restaurante.restaurantId")
    public List<MenuItemDTO> getMenuItemsByRestauranteId(Restaurante restaurante) {
        List<MenuItem> menuItems = menuItemRepository.findByRestaurante(restaurante);
        return menuItems.stream()
                .map(this::toDTO)
                .toList();
    }

    public MenuItemDTO createMenuItem (MenuItemDTO menuItemDTO, Integer restauranteId) {
        Restaurante restaurante = restauranteRepository.findById(restauranteId)
                .orElseThrow(() -> new RestauranteNotFoundException("Restaurante no encontrado"));
        MenuItem menuItem = new MenuItem(
                menuItemDTO.menuItemId(),
                menuItemDTO.nombre(),
                menuItemDTO.precio(),
                menuItemDTO.stock(),
                menuItemDTO.imageUrl(),
                restaurante
        );
        menuItemRepository.save(menuItem);
        return toDTO(menuItem);
    }

    public MenuItemDTO uploadImage(Integer menuItemId, MultipartFile file) throws IOException {
        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new RestauranteNotFoundException("Item de menú no encontrado"));

        String oldImageFileName = menuItem.getImagenUrl();

        String fileName = imageService.uploadImage(file ,oldImageFileName);

        menuItem.setImagenUrl(fileName);
        menuItemRepository.save(menuItem);
        return toDTO(menuItem);
    }

    public BigDecimal getPrecioByMenuItemId(Integer menuItemId) {
        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new RestauranteNotFoundException("Item de menú no encontrado"));
        return menuItem.getPrecio();
    }

    private MenuItemDTO toDTO(MenuItem menuItem) {
        String imageUrl = Optional.ofNullable(menuItem.getImagenUrl())
                .map(fileName -> baseUrl + "/api/v1/menu-items/imagenes/" + fileName)
                .orElse(null);
        return new MenuItemDTO(
                menuItem.getItemId(),
                menuItem.getNombre(),
                menuItem.getPrecio(),
                menuItem.getStock(),
                imageUrl
        );
    }

}
