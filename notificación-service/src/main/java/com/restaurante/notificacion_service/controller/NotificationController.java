package com.restaurante.notificacion_service.controller;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.restaurante.notificacion_service.dto.APIResponse;
import com.restaurante.notificacion_service.dto.CorreoRequest;
import com.restaurante.notificacion_service.dto.CorreoResetRequest;
import com.restaurante.notificacion_service.dto.PedidoResponse;
import com.restaurante.notificacion_service.kafka.CorreoProducerService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/notifications")
@Slf4j
public class NotificationController {
	 private final CorreoProducerService correoProducerService;

	    // send email notification when use register
	    @PostMapping("/welcome-email")
	    public String enviarCorreo(@RequestBody CorreoRequest correoRequest) {
	    	correoProducerService.enviarCorreo(correoRequest);
	        return "Correo enviado exitosamente";
	    }

	    @PostMapping("/order")
	    public ResponseEntity<String> enviarPedidoNotificacion(@RequestBody PedidoResponse pedidoResponse) {
	    	correoProducerService.enviarPedidoNotificacion(pedidoResponse);
	        return ResponseEntity.ok("Notificación de pedido enviada exitosamente");
	    }

	    @PostMapping("/reset-password-email")
	    public ResponseEntity<APIResponse> enviarCorreo(@RequestBody CorreoResetRequest request) {
	        try {
	            correoProducerService.sendPasswordResetRequest(request.getToCorreo() ,request.getTemplateData());
	            return ResponseEntity.ok(new APIResponse(true, "Correo enviado exitosamente"));
	        } catch (Exception e) {
	            log.error("Failed to send email", e);
	            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
	                    .body(new APIResponse(false, e.getMessage()));
	        }
	    }
}
