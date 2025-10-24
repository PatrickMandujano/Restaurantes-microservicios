package com.restaurante.pedido_service.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.restaurante.pedido_service.dto.PedidoRequest;
import com.restaurante.pedido_service.dto.PedidoResponse;
import com.restaurante.pedido_service.service.PedidoService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/pedidos")
public class PedidoController {
    private final PedidoService pedidoService;

    @PostMapping()
    public ResponseEntity<PedidoResponse> createPedido(@RequestBody PedidoRequest pedidoRequest) {
    	PedidoResponse pedidoResponse = pedidoService.createOrder(pedidoRequest);
        return new ResponseEntity<>(pedidoResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{pedidoId}")
    public ResponseEntity<PedidoResponse> getPedido(@PathVariable Integer pedidoId) {
    	PedidoResponse pedidoResponse = pedidoService.getOrderById(pedidoId);
        return new ResponseEntity<>(pedidoResponse, HttpStatus.OK);
    }

    //paginación en la vista de los pedidos
    @GetMapping()
    public ResponseEntity<Page<PedidoResponse>> getAllPedido(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PedidoResponse> pedidos = pedidoService.getAllOrders(pageable);
        return ResponseEntity.ok(pedidos);
    }
}
