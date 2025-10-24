package com.restaurante.equipoRest.restaurante_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.restaurante.equipoRest.restaurante_service.dto.RestauranteDTO;
import com.restaurante.equipoRest.restaurante_service.exception.RestauranteNotFoundException;
import com.restaurante.equipoRest.restaurante_service.model.Restaurante;
import com.restaurante.equipoRest.restaurante_service.repository.RestauranteRepository;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RestauranteService {
    private final RestauranteRepository restauranteRepository;
    private final FileStorageService fileStorageService;

    @Value("${app.base-url}")
    private String baseUrl;

    public RestauranteDTO createRestaurante(RestauranteDTO restauranteDTO) {
        Restaurante restaurante = new Restaurante(
                restauranteDTO.restauranteId(),
                restauranteDTO.nombre(),
                restauranteDTO.direccion(),
                restauranteDTO.imagen()
        );
        restauranteRepository.save(restaurante);
        return toDTO(restaurante);
    }

    public List<RestauranteDTO> getAllRestaurantes() {
        return restauranteRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    // upload image for restaurant
    public RestauranteDTO uploadImage(Integer restauranteId, MultipartFile file) throws IOException {
        Restaurante restaurante = restauranteRepository.findById(restauranteId)
                .orElseThrow(() -> new RestauranteNotFoundException("Restaurante no encontrado"));

        // Get old image filename before updating
        String oldImageFileName = restaurante.getImagen();

        String newImageFileName = fileStorageService.uploadImage(file, oldImageFileName);

        restaurante.setImagen(newImageFileName);
        restauranteRepository.save(restaurante);

        log.info("Successfully updated image for restaurant {}: {} -> {}",
                restauranteId, oldImageFileName, newImageFileName);
        return toDTO(restaurante);
    }

    @Cacheable(value = "restaurantes" , key = "#pageable.pageNumber")
    public Page<RestauranteDTO> getRestaurantsByPage(Pageable pageable) {
        return restauranteRepository.findAll(pageable)
                .map(this::toDTO);
    }
    private RestauranteDTO toDTO(Restaurante restaurante) {
        String imageUrl = Optional.ofNullable(restaurante.getImagen())
                .map(fileName -> baseUrl + "/api/v1/restaurants/images/" + fileName)
                .orElse(null);
        return new RestauranteDTO(
                restaurante.getRestauranteId(),
                restaurante.getNombre(),
                restaurante.getDireccion(),
                imageUrl
        );
    }

    @Cacheable(value = "restaurante", key = "#restauranteId")
    public Restaurante getRestauranteById(Integer restauranteId) {
        return restauranteRepository.findById(restauranteId)
                .orElseThrow(() -> new RestauranteNotFoundException("Restaurante no encontrado"));
    }

    public Page<RestauranteDTO> searchRestaurantes(String keyword, Pageable pageable) {
    	// Maneje "keywords" null o empty configurándolos como nulas para activar el comportamiento de "todos los resultados"
        if (keyword == null || keyword.trim().isEmpty()) {
            keyword = null;
        }
        return restauranteRepository.searchByKeyword(keyword, pageable)
                .map(this::toDTO);
    }
}
