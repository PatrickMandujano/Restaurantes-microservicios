package com.restaurante.pedido_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoItemResponse {
    private Integer pedidoItemId;
    private Integer menuItemId;
    private Integer cantidad;
    private BigDecimal subtotal;
}
