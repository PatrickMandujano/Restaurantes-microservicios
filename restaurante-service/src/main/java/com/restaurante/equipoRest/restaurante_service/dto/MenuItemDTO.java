package com.restaurante.equipoRest.restaurante_service.dto;

import java.math.BigDecimal;

public record MenuItemDTO(
        Integer menuItemId, String nombre, BigDecimal precio, Integer stock , String imageUrl
) {
}
