package com.restaurante.notificacion_service.kafka;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.restaurante.notificacion_service.dto.CorreoRequest;
import com.restaurante.notificacion_service.dto.CorreoResetRequest;
import com.restaurante.notificacion_service.dto.PedidoResponse;
import com.restaurante.notificacion_service.service.CorreoService;

@Service
@RequiredArgsConstructor
public class NotificacionKafkaConsumer {
	private final static Logger logger = LoggerFactory.getLogger(NotificacionKafkaConsumer .class);
    private final CorreoService correoService;

    @KafkaListener(topics =
            {"${kafka.email-register-topic}", "${kafka.forgot-password-topic}","${kafka.order-notification-topic}"} ,
            groupId = "${spring.kafka.consumer.group-id}")
    public void listen(ConsumerRecord<String, Object> record) {
        Object message = record.value();
        try {
            if (message instanceof CorreoRequest correoRequest) {
                correoService.enviarCorreo(correoRequest.getToCorreo(), correoRequest.getNombreusuario());
                logger.info("Correo electrónico estándar enviado correctamente a {}", correoRequest.getToCorreo());
            } else if (message instanceof CorreoResetRequest resetRequest) {
                correoService.enviarCorreoRecuperacionContrasena(resetRequest.getToCorreo(), resetRequest.getTemplateData());
                logger.info("Correo de recuperación de contraseña se envió correctamente a {}", resetRequest.getToCorreo());
            } else if (message instanceof PedidoResponse pedidoResponse) {
            	correoService.enviarCorreoConfirmacionPedido(pedidoResponse.getCorreoContacto(), pedidoResponse);
                logger.info("Notificación de pedido enviada correctamente a {}", pedidoResponse.getCorreoContacto());
            } else {
                logger.warn("Se recibió un tipo de mensaje desconocido: {}", message.getClass().getSimpleName());
            }
        } catch (Exception e) {
            logger.error("Error al procesar el mensaje de Kafka:: {}", e.getMessage(), e);
        }
    }
}
