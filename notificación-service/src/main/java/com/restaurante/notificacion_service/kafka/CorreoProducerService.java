package com.restaurante.notificacion_service.kafka;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.restaurante.notificacion_service.dto.CorreoRequest;
import com.restaurante.notificacion_service.dto.CorreoResetRequest;
import com.restaurante.notificacion_service.dto.PedidoResponse;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CorreoProducerService {// Servicio para enviar solicitudes de correo electrónico a un Kafka topic.
	private final static Logger logger = LoggerFactory.getLogger(CorreoProducerService.class);
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${kafka.email-register-topic}")
    private String REGISTER_TOPIC;

    @Value("${kafka.forgot-password-topic}")
    private String FORGOT_PASSWORD_TOPIC;

    @Value("${kafka.order-notification-topic}")
    private String ORDER_TOPIC ;

    public void enviarCorreo(CorreoRequest correoRequest) {
        kafkaTemplate.send(REGISTER_TOPIC, correoRequest);
        logger.info("Sent email request to Kafka topic: {}", REGISTER_TOPIC);
    }

    public void sendPasswordResetRequest(String toCorreo, Map<String, String> templateData) {
        CorreoResetRequest message = new CorreoResetRequest(toCorreo, null, templateData);
        kafkaTemplate.send(FORGOT_PASSWORD_TOPIC, message);
        logger.info("Sent password reset request to Kafka topic: {}", FORGOT_PASSWORD_TOPIC);
    }

    public void enviarPedidoNotificacion(PedidoResponse pedidoResponse) {
        kafkaTemplate.send(ORDER_TOPIC, pedidoResponse);
        logger.info("Sent order notification to Kafka topic: {}", REGISTER_TOPIC);
    }
}
