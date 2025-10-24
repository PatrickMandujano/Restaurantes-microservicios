package com.restaurante.pedido_service.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service", url = "http://localhost:8082")
public interface RestauranteClient {
    @GetMapping("/api/v1/menu-items/{menuItemId}")
    BigDecimal getPrecioByMenuItemId(@PathVariable Integer menuItemId);
}