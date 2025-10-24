package com.restaurante.equipoRest.restaurante_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.restaurante.equipoRest.restaurante_service.dto.MenuItemDTO;
import com.restaurante.equipoRest.restaurante_service.exception.ResourceNotFoundException;
import com.restaurante.equipoRest.restaurante_service.model.Restaurante;
import com.restaurante.equipoRest.restaurante_service.service.FileStorageService;
import com.restaurante.equipoRest.restaurante_service.service.MenuItemService;
import com.restaurante.equipoRest.restaurante_service.service.RestauranteService;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/menu-items")

public class MenuItemController {
    private final MenuItemService menuItemService;
    private final RestauranteService restauranteService;
    private final FileStorageService imageService;

    @PostMapping("/{restauranteId}")
    public ResponseEntity<MenuItemDTO> createMenuItem(@PathVariable Integer restauranteId, @RequestBody MenuItemDTO menuItemDTO) {
        MenuItemDTO createdMenuItem = menuItemService.createMenuItem(menuItemDTO ,restauranteId);
        return ResponseEntity.ok(createdMenuItem);
    }

    @GetMapping("/restaurante/{restauranteId}")
    public ResponseEntity<List<MenuItemDTO>> getMenuItemsByRestauranteId(@PathVariable Integer restauranteId) {
        Restaurante restaurante = restauranteService.getRestauranteById(restauranteId);
        if (restaurante == null) {
            return ResponseEntity.notFound().build();
        }
        List<MenuItemDTO> menuItems = menuItemService.getMenuItemsByRestauranteId(restaurante);
        return ResponseEntity.ok(menuItems);
    }

    @PostMapping("/{menuItemId}/upload-image")
    public ResponseEntity<MenuItemDTO> uploadImage(
            @PathVariable Integer menuItemId,
            @RequestParam("file") MultipartFile file) {
        try {
            MenuItemDTO menuItemDTO = menuItemService.uploadImage(menuItemId, file);
            return ResponseEntity.ok(menuItemDTO);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/images/{filename:.+}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        Resource resource = imageService.getImage(filename);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .header(HttpHeaders.CACHE_CONTROL, "max-age=31536000") // Cache for 1 year
                .body(resource);
    }

    // get price by menu item id
    @GetMapping("/{menuItemId}")
    public ResponseEntity<BigDecimal> getPrecioByMenuItemId(@PathVariable Integer menuItemId) {
        BigDecimal price = menuItemService.getPrecioByMenuItemId(menuItemId);
        return ResponseEntity.ok(price);
    }

}
