package com.restaurante.pedido_service.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponse {
    private Integer pedidoId;
    private Integer usuarioId;
    private LocalDateTime fechaPedido;
    private BigDecimal cantidadTotal;
    private String estado;
    private String estadoPago;
    private String nombreDestinatario;
    private String correoContacto;
    private String direccionEnvio;
    private String telefonoContacto;
    private List<PedidoItemResponse> items;

}