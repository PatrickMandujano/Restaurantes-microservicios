package com.restaurante.pedido_service.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.restaurante.pedido_service.client.NotificacionClient;
import com.restaurante.pedido_service.client.RestauranteClient;
import com.restaurante.pedido_service.client.UsuarioServiceClient;
import com.restaurante.pedido_service.constant.Constantes;
import com.restaurante.pedido_service.dto.PedidoItemResponse;
import com.restaurante.pedido_service.dto.PedidoRequest;
import com.restaurante.pedido_service.dto.PedidoResponse;
import com.restaurante.pedido_service.dto.UsuarioDTO;
import com.restaurante.pedido_service.exception.ResourceNotFoundException;
import com.restaurante.pedido_service.model.Pedido;
import com.restaurante.pedido_service.model.PedidoItem;
import com.restaurante.pedido_service.repository.PedidoRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoService {

    Logger logger = LoggerFactory.getLogger(PedidoService.class);

    private final UsuarioServiceClient usuarioServiceClient;
    private final PedidoRepository pedidoRepository;
    private final RestauranteClient restauranteClient;
    private final NotificacionClient notificacionClient;

    // create order
    public PedidoResponse createOrder(PedidoRequest pedidoRequest) {
    	Pedido pedido = new Pedido();
        pedido.setUsuarioId(pedidoRequest.getUsuarioId());
        pedido.setEstado(Pedido.EstadoPedido.PENDIENTE);
        pedido.setEstadoPago(Pedido.EstadoPago.PENDIENTE);
        pedido.setFechaPedido(LocalDateTime.now());
        pedido.setNombreDestinatario(pedidoRequest.getNombreDestinatario());
        pedido.setCorreoContacto(pedidoRequest.getCorreoContacto());
        pedido.setDireccionEnvio(pedidoRequest.getDireccionEnvio());
        pedido.setTelefonoContacto(pedidoRequest.getTelefonoContacto());

        List<PedidoItem> pedidoItems = pedidoRequest.getItems().stream()
                .map(pedidoItemRequest -> {
                    PedidoItem pedidoItem = new PedidoItem();
                    pedidoItem.setPedido(pedido);
                    pedidoItem.setMenuItemId(pedidoItemRequest.getMenuItemId());
                    pedidoItem.setCantidad(pedidoItemRequest.getCantidad());
                    pedidoItem.setSubtotal(
                            calcularSubtotal(pedidoItemRequest.getMenuItemId(), pedidoItemRequest.getCantidad()));
                    return pedidoItem;
                })
                .collect(Collectors.toList());

        pedido.setPedidoItems(pedidoItems);
        BigDecimal subtotal = pedidoItems.stream()
                .map(PedidoItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // calculate tax
        BigDecimal tax = subtotal.multiply(Constantes.IGV);

        pedido.setCantidadTotal(subtotal.add(tax));

        Pedido pedidoGuardado = pedidoRepository.save(pedido);
        logger.info("Orden creada: " + pedidoGuardado);

        // send order notification
        PedidoResponse pedidoResponse = pedidoToPedidoResponse(pedidoGuardado);
        sendOrderNotification(pedidoResponse);

        return pedidoResponse;
    }

    private BigDecimal calcularSubtotal(Integer menuItemId, Integer cantidad) {
        BigDecimal precio = restauranteClient.getPrecioByMenuItemId(menuItemId);
        return precio.multiply(BigDecimal.valueOf(cantidad));
    }

    // get all orders
    public Page<PedidoResponse> getAllOrders(Pageable pageable) {
        return pedidoRepository.findAll(pageable)
                .map(this::pedidoToPedidoResponse);
    }

    public PedidoResponse getOrderById(Integer pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));
        return pedidoToPedidoResponse(pedido);
    }


    private PedidoResponse pedidoToPedidoResponse(Pedido pedido) {
    	PedidoResponse response = new PedidoResponse();
        response.setPedidoId(pedido.getPedidoId());
        response.setUsuarioId(pedido.getUsuarioId());
        response.setFechaPedido(LocalDateTime.now());
        response.setCantidadTotal(pedido.getCantidadTotal());
        response.setEstado(pedido.getEstado().name());
        response.setEstadoPago(pedido.getEstadoPago().name());
        response.setNombreDestinatario(pedido.getNombreDestinatario());
        response.setCorreoContacto(pedido.getCorreoContacto());
        response.setDireccionEnvio(pedido.getDireccionEnvio());
        response.setTelefonoContacto(pedido.getTelefonoContacto());

        List<PedidoItemResponse> itemResponses = pedido.getPedidoItems().stream()
                .map(item -> {
                    PedidoItemResponse itemResponse = new PedidoItemResponse();
                    itemResponse.setPedidoItemId(item.getPedidoItemId());
                    itemResponse.setMenuItemId(item.getMenuItemId());
                    itemResponse.setCantidad(item.getCantidad());
                    itemResponse.setSubtotal(item.getSubtotal());
                    return itemResponse;
                })
                .collect(Collectors.toList());

        response.setItems(itemResponses);
        return response;
    }

    private void sendOrderNotification(PedidoResponse pedidoResponse) {
        CompletableFuture.runAsync(() -> {
            notificacionClient.enviarPedidoNotificacion(pedidoResponse);
        }).exceptionally(ex -> {
            logger.error("Error al enviar notificación de pedido a pedido: {}", pedidoResponse.getPedidoId(), ex);
            return null;
        });
    }

    public UsuarioDTO getPedidoInfo(Integer usuarioId) {
    	UsuarioDTO usuarioDTO = usuarioServiceClient.getUserById(usuarioId);
        return  usuarioDTO;
    }

}
