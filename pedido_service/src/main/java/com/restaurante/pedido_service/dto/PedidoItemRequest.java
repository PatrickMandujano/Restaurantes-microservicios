package com.restaurante.pedido_service.dto;

import lombok.Data;

@Data
public class PedidoItemRequest {
    private Integer menuItemId;
    private Integer cantidad;
}
