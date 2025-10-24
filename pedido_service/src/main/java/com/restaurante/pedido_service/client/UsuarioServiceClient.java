package com.restaurante.pedido_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.restaurante.pedido_service.dto.UsuarioDTO;

@FeignClient(name = "usuario-service", url = "http://localhost:8081")
public interface UsuarioServiceClient {

    @GetMapping("/api/v1/usuarios/{usuarioId}")
    UsuarioDTO getUserById(@PathVariable Integer usuarioId);
}
