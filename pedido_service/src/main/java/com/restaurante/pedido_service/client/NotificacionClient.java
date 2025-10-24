package com.restaurante.pedido_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.restaurante.pedido_service.dto.PedidoResponse;

@FeignClient(name = "notificacion-service", url = "http://localhost:8084")
public interface NotificacionClient {
    @PostMapping("/api/v1/notificaciones/pedido")
    String enviarPedidoNotificacion(@RequestBody PedidoResponse pedidoResponse);
}
