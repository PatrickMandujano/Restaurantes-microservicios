package com.restaurante.pedido_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PedidoRequest {
    private Integer usuarioId;
    private String nombreDestinatario;
    private String correoContacto;
    private String direccionEnvio;
    private String telefonoContacto;
    private List<PedidoItemRequest> items;
}
