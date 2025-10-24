package com.restaurante.equipoRest.restaurante_service.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.restaurante.equipoRest.restaurante_service.dto.RestauranteDTO;
import com.restaurante.equipoRest.restaurante_service.exception.RestauranteNotFoundException;
import com.restaurante.equipoRest.restaurante_service.service.FileStorageService;
import com.restaurante.equipoRest.restaurante_service.service.RestauranteService;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestauranteService restauranteService;
    private final FileStorageService imageService;

    @PostMapping
    public ResponseEntity<RestauranteDTO> createRestaurant(@RequestBody RestauranteDTO restauranteDTO) {
        RestauranteDTO restauranteCreado = restauranteService.createRestaurante(restauranteDTO);
        return new ResponseEntity<>(restauranteCreado ,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<RestauranteDTO>> getAllRestaurantes(@RequestParam int page,
                                                                 @RequestParam int size ,
                                                                 @RequestParam(required = false) String keyword) {
        Pageable pageable = PageRequest.of(page, size);
        if (keyword != null && !keyword.isEmpty()) {
            return ResponseEntity.ok(restauranteService.searchRestaurantes(keyword, pageable));
        }
        return ResponseEntity.ok(restauranteService.getRestaurantsByPage(pageable));
    }

    @PostMapping("/{restaurantId}/upload-image")
    public ResponseEntity<RestauranteDTO> uploadImage(
            @PathVariable Integer restaurantId,
            @RequestParam("file") MultipartFile file) {
        try {
            RestauranteDTO updatedRestaurante = restauranteService.uploadImage(restaurantId, file);
            return ResponseEntity.ok(updatedRestaurante);
        } catch (RestauranteNotFoundException e) {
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

}
